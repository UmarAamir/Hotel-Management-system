<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Make a Reservation</title>
    <style>
        body {
            background-color: #F0F0F0;
            font-family: Arial, sans-serif;
        }
        table {
            margin: 20px auto;
            border-collapse: collapse;
            background: white;
        }
        td {
            padding: 10px;
        }
        .error {
            color: red;
            font-weight: bold;
        }
    </style>
</head>
<body>
<center>

<%
String error = (String) request.getAttribute("error");
if (error != null) {
%>
    <p class="error"><%= error %></p>
<%
}
%>

<h2>Select Your Room</h2>

<form action="ReservationServlet" method="POST">
    <table>
        <tr>
            <td>Room Type:</td>
            <td><input type="text" name="room_type" size="30"></td>
        </tr>

        <tr>
            <td>Check-in Date:</td>
            <td><input type="date" name="check_in"></td>
        </tr>

        <tr>
            <td>Check-out Date:</td>
            <td><input type="date" name="check_out"></td>
        </tr>

        <tr>
            <td>Number of Guests:</td>
            <td><input type="number" name="num_guests"></td>
        </tr>

        <tr>
            <td>Special Requests:</td>
            <td><input type="text" name="special_requests" size="30"></td>
        </tr>

        <tr>
            <td colspan="2" style="text-align:center;">
                <input type="submit" value="Make Reservation">
            </td>
        </tr>
    </table>
</form>

<br>
<a href="index.jsp">Back Home</a>

</center>
</body>
</html>