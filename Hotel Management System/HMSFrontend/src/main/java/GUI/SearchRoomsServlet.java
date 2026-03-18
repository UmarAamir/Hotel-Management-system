package GUI;

import Helper.RoomInfo;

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
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

@WebServlet("/SearchRoomsServlet")
public class SearchRoomsServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String roomType = request.getParameter("roomType");

        String apiUrl = "http://localhost:8080/HMSRoomService/webapi/rooms/search?roomType=" + roomType;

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

        List<RoomInfo> rooms = new ArrayList<>();

        rooms = mapper.readValue(
                json.toString(),
                mapper.getTypeFactory().constructCollectionType(List.class, RoomInfo.class)
        );

        request.setAttribute("roomType", roomType);
        request.setAttribute("rooms", rooms);

        RequestDispatcher rd = request.getRequestDispatcher("/SearchResults.jsp");
        rd.forward(request, response);
    }
}