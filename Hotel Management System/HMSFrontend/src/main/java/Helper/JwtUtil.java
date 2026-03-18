package Helper;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class JwtUtil {

    private static final String SECRET = "lab4-super-secret-key";
    private static final long EXPIRATION_MS = 60 * 60 * 1000; // 1 hour

    public static String generateToken(int userId, String email, String role) {
        try {
            String header = "{\"alg\":\"HS256\",\"typ\":\"JWT\"}";
            long exp = System.currentTimeMillis() + EXPIRATION_MS;

            String payload = "{\"userId\":" + userId
                    + ",\"email\":\"" + escape(email) + "\""
                    + ",\"role\":\"" + escape(role) + "\""
                    + ",\"exp\":" + exp + "}";

            String headerEncoded = base64UrlEncode(header.getBytes(StandardCharsets.UTF_8));
            String payloadEncoded = base64UrlEncode(payload.getBytes(StandardCharsets.UTF_8));

            String signature = sign(headerEncoded + "." + payloadEncoded);

            return headerEncoded + "." + payloadEncoded + "." + signature;
        } catch (Exception e) {
            throw new RuntimeException("Error generating JWT", e);
        }
    }

    public static boolean validateToken(String token) {
        try {
            String[] parts = token.split("\\.");
            if (parts.length != 3) return false;

            String data = parts[0] + "." + parts[1];
            String expectedSignature = sign(data);

            if (!expectedSignature.equals(parts[2])) return false;

            String payloadJson = new String(Base64.getUrlDecoder().decode(parts[1]), StandardCharsets.UTF_8);
            long exp = extractLong(payloadJson, "exp");

            return System.currentTimeMillis() < exp;
        } catch (Exception e) {
            return false;
        }
    }

    public static int getUserId(String token) {
        try {
            String payloadJson = getPayloadJson(token);
            return (int) extractLong(payloadJson, "userId");
        } catch (Exception e) {
            return -1;
        }
    }

    public static String getEmail(String token) {
        try {
            String payloadJson = getPayloadJson(token);
            return extractString(payloadJson, "email");
        } catch (Exception e) {
            return null;
        }
    }

    public static String getRole(String token) {
        try {
            String payloadJson = getPayloadJson(token);
            return extractString(payloadJson, "role");
        } catch (Exception e) {
            return null;
        }
    }

    private static String getPayloadJson(String token) {
        String[] parts = token.split("\\.");
        return new String(Base64.getUrlDecoder().decode(parts[1]), StandardCharsets.UTF_8);
    }

    private static String sign(String data) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        SecretKeySpec secretKeySpec = new SecretKeySpec(SECRET.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
        mac.init(secretKeySpec);
        byte[] signatureBytes = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
        return base64UrlEncode(signatureBytes);
    }

    private static String base64UrlEncode(byte[] bytes) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    private static String escape(String s) {
        return s.replace("\"", "\\\"");
    }

    private static long extractLong(String json, String key) {
        Pattern p = Pattern.compile("\"" + key + "\":(\\d+)");
        Matcher m = p.matcher(json);
        if (m.find()) {
            return Long.parseLong(m.group(1));
        }
        throw new RuntimeException("Key not found: " + key);
    }

    private static String extractString(String json, String key) {
        Pattern p = Pattern.compile("\"" + key + "\":\"([^\"]*)\"");
        Matcher m = p.matcher(json);
        if (m.find()) {
            return m.group(1);
        }
        throw new RuntimeException("Key not found: " + key);
    }
}