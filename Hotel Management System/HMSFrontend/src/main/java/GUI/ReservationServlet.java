package GUI;

import Helper.JwtUtil;
import Helper.ReservationInfo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.sql.Date;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.fasterxml.jackson.databind.ObjectMapper;

@WebServlet("/ReservationServlet")
public class ReservationServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String token = null;
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("jwtToken".equals(c.getName())) {
                    token = c.getValue();
                    break;
                }
            }
        }

        if (token == null || !JwtUtil.validateToken(token)) {
            response.sendRedirect("login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        String roomType = request.getParameter("room_type");
        String checkInStr = request.getParameter("check_in");
        String checkOutStr = request.getParameter("check_out");
        String numGuestsStr = request.getParameter("num_guests");
        String requests = request.getParameter("special_requests");

        if (roomType == null || checkInStr == null || checkOutStr == null || numGuestsStr == null
                || roomType.trim().isEmpty() || checkInStr.trim().isEmpty()
                || checkOutStr.trim().isEmpty() || numGuestsStr.trim().isEmpty()) {

            request.setAttribute("error", "Please fill in all fields.");
            RequestDispatcher rd = request.getRequestDispatcher("/reservation.jsp");
            rd.forward(request, response);
            return;
        }

        Date checkIn;
        Date checkOut;
        int numGuests;

        try {
            checkIn = Date.valueOf(checkInStr.trim());
            checkOut = Date.valueOf(checkOutStr.trim());
            numGuests = Integer.parseInt(numGuestsStr.trim());
        } catch (Exception e) {
            request.setAttribute("error", "Invalid date or number format.");
            request.getRequestDispatcher("/reservation.jsp").forward(request, response);
            return;
        }

        if (numGuests <= 0) {
            request.setAttribute("error", "Number of guests must be at least 1.");
            request.getRequestDispatcher("/reservation.jsp").forward(request, response);
            return;
        }

        if (!checkIn.before(checkOut)) {
            request.setAttribute("error", "Check-in date must be before check-out date.");
            request.getRequestDispatcher("/reservation.jsp").forward(request, response);
            return;
        }

        Date today = new Date(System.currentTimeMillis());
        if (checkIn.before(today)) {
            request.setAttribute("error", "Check-in date cannot be in the past.");
            request.getRequestDispatcher("/reservation.jsp").forward(request, response);
            return;
        }

        URL url = new URL("http://localhost:8080/HMSReservationService/webapi/reservations/create");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

        String params =
                "userId=" + URLEncoder.encode(String.valueOf(userId), "UTF-8") +
                "&roomType=" + URLEncoder.encode(roomType.trim(), "UTF-8") +
                "&checkIn=" + URLEncoder.encode(checkIn.toString(), "UTF-8") +
                "&checkOut=" + URLEncoder.encode(checkOut.toString(), "UTF-8") +
                "&numGuests=" + URLEncoder.encode(String.valueOf(numGuests), "UTF-8") +
                "&specialRequests=" + URLEncoder.encode(requests == null ? "" : requests.trim(), "UTF-8");

        OutputStream os = conn.getOutputStream();
        os.write(params.getBytes("UTF-8"));
        os.flush();
        os.close();

        if (conn.getResponseCode() != 200) {
            request.setAttribute("error", "Unable to create reservation.");
            request.getRequestDispatcher("/reservation.jsp").forward(request, response);
            return;
        }

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(conn.getInputStream()));

        String line;
        StringBuilder json = new StringBuilder();

        while ((line = reader.readLine()) != null) {
            json.append(line);
        }

        reader.close();

        if (json.toString().trim().equals("") || json.toString().trim().equals("null")) {
            request.setAttribute("error", "No available room for that type.");
            request.getRequestDispatcher("/reservation.jsp").forward(request, response);
            return;
        }

        ObjectMapper mapper = new ObjectMapper();
        ReservationInfo info = mapper.readValue(json.toString(), ReservationInfo.class);

        String username = (String) session.getAttribute("username");

        request.setAttribute("username", username);
        request.setAttribute("roomType", roomType.trim());
        request.setAttribute("checkIn", checkIn.toString());
        request.setAttribute("checkOut", checkOut.toString());
        request.setAttribute("numGuests", numGuests);
        request.setAttribute("special_requests", (requests == null ? "" : requests.trim()));
        request.setAttribute("reservationId", info.getReservationId());

        RequestDispatcher rd = request.getRequestDispatcher("/ReservationConfirmation.jsp");
        rd.forward(request, response);
    }
}
