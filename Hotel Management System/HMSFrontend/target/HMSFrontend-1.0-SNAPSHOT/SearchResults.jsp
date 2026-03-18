<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="Helper.RoomInfo" %>
<html>
<head>
    <title>Search Results</title>
    <style>
        body {
            background-color: #F0F0F0;
            font-family: Arial, sans-serif;
            text-align: center;
        }
        table {
            border-collapse: collapse;
            margin: 20px auto;
            background: white;
        }
        th, td {
            border: 1px solid #ccc;
            padding: 10px 14px;
        }
        th {
            background: #e6e6e6;
        }
    </style>
</head>
<body>
<center>
    <h2>Search Results</h2>

    <%
        String roomType = (String) request.getAttribute("roomType");
        List<RoomInfo> rooms = (List<RoomInfo>) request.getAttribute("rooms");
    %>

    <p>Room Type: <b><%= roomType %></b></p>

    <% if (rooms == null || rooms.isEmpty()) { %>
        <p><b>No available rooms found.</b></p>
    <% } else { %>
        <table>
            <tr>
                <th>Room ID</th>
                <th>Room Type</th>
                <th>Status</th>
                <th>Price</th>
            </tr>
            <% for (RoomInfo r : rooms) { %>
                <tr>
                    <td><%= r.getRoomId() %></td>
                    <td><%= r.getRoomType() %></td>
                    <td><%= r.getStatus() %></td>
                    <td><%= r.getPrice() %></td>
                </tr>
            <% } %>
        </table>
    <% } %>

    <br>
    <a href="SearchRooms.jsp">Search Again</a> |
    <a href="index.jsp">Home</a>
</center>
</body>
</html>