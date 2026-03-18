package GUI;

import Helper.LoginResponse;
import Helper.UserInfo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.fasterxml.jackson.databind.ObjectMapper;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("username");
        String password = request.getParameter("password");

        URL url = new URL("http://localhost:8080/HMSAccountService/webapi/account/login");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

        String params = "email=" + email + "&password=" + password;

        OutputStream os = conn.getOutputStream();
        os.write(params.getBytes());
        os.flush();
        os.close();

        if (conn.getResponseCode() != 200) {
            request.setAttribute("error", "Invalid credentials");
            RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
            rd.forward(request, response);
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
            request.setAttribute("error", "Invalid credentials");
            RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
            rd.forward(request, response);
            return;
        }

        ObjectMapper mapper = new ObjectMapper();
        LoginResponse loginResponse = mapper.readValue(json.toString(), LoginResponse.class);

        UserInfo u = loginResponse.getUser();
        String token = loginResponse.getToken();

        HttpSession session = request.getSession(true);
        session.setAttribute("userId", u.getUserId());
        session.setAttribute("username", u.getEmail());
        session.setAttribute("role",u.getRole());

        Cookie jwtCookie = new Cookie("jwtToken", token);
        jwtCookie.setPath("/");
        jwtCookie.setHttpOnly(true);
        response.addCookie(jwtCookie);

        response.sendRedirect("index.jsp");
    }
}
