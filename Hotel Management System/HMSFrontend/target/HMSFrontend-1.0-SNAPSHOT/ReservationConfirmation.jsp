<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Reservation Confirmation</title>
    <style>
        body { 
            background-color: #F0F0F0; 
            font-family: Arial, sans-serif;
        }
        table {
            border-collapse: collapse;
            margin: 20px auto;
        }
        td {
            padding: 10px;
            border: 1px solid #ccc;
        }
        .success {
            color: green;
            font-weight: bold;
        }
    </style>
</head>
<body>
    <center>
        <h2>Reservation Confirmation</h2>
        <p class="success">Thank you for your reservation, <%= request.getAttribute("username") %>!</p>
        <table>
            <tr>
                <td><strong>Room Type:</strong></td>
                <td><%= request.getAttribute("roomType") %></td>
            </tr>
            <tr>
                <td><strong>Check-in Date:</strong></td>
                <td><%= request.getAttribute("checkIn") %></td>
            </tr>
            <tr>
                <td><strong>Check-out Date:</strong></td>
                <td><%= request.getAttribute("checkOut") %></td>
            </tr>
            <tr>
                <td><strong>Number of Guests:</strong></td>
                <td><%= request.getAttribute("numGuests") %></td>
            </tr>
        </table>
        <p class="success">Your reservation has been confirmed!</p>
        <br>
        <a href="reservation.jsp">Make Another Reservation</a> | 
        <a href="index.jsp">Go to Home</a>
    </center>
</body>
</html>


