package GUI;

import Helper.JwtUtil;
import Helper.ReservationInfo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.fasterxml.jackson.databind.ObjectMapper;

@WebServlet("/ViewAllReservationsServlet")
public class ViewAllReservationsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("username") == null) {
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

        String roleFromToken = JwtUtil.getRole(token);
        if (!"manager".equalsIgnoreCase(roleFromToken)) {
            response.sendRedirect("index.jsp");
            return;
        }

        String apiUrl = "http://localhost:8080/HMSReservationService/webapi/reservations/all";

        URL url = new URL(apiUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(conn.getInputStream()));

        String line;
        StringBuilder json = new StringBuilder();

        while ((line = reader.readLine()) != null) {
            json.append(line);
        }

        reader.close();

        ObjectMapper mapper = new ObjectMapper();
        List<ReservationInfo> reservations = new ArrayList<ReservationInfo>();

        reservations = mapper.readValue(
                json.toString(),
                mapper.getTypeFactory().constructCollectionType(List.class, ReservationInfo.class)
        );

        request.setAttribute("reservations", reservations);

        if (reservations == null || reservations.isEmpty()) {
            request.setAttribute("message", "No reservations found.");
        }

        RequestDispatcher rd = request.getRequestDispatcher("/ViewAllReservations.jsp");
        rd.forward(request, response);
    }
}
