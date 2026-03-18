<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="Helper.ReservationInfo"%>

<!DOCTYPE html>
<html>
<head>
    <title>All Reservations</title>
    <style>
        body { font-family: Arial, sans-serif; background: #F0F0F0; }
        h2 { text-align: center; }
        table { border-collapse: collapse; margin: 20px auto; background: white; }
        th, td { border: 1px solid #ccc; padding: 10px 14px; text-align: center; }
        th { background: #e6e6e6; }
        .links { text-align: center; margin-top: 15px; }
    </style>
</head>
<body>

<h2>All Reservations (Manager View)</h2>

<%
    List<ReservationInfo> reservations = (List<ReservationInfo>) request.getAttribute("reservations");
    if (reservations == null || reservations.isEmpty()) {
%>
        <p style="text-align:center;">No reservations found.</p>
<%
    } else {
%>
    <table>
        <tr>
            <th>Reservation ID</th>
            <th>Guest Email</th>
            <th>Room Type</th>
            <th>Price</th>
            <th>Check-in</th>
            <th>Check-out</th>
            <th>Guests</th>
            <th>Special Requests</th>
        </tr>

        <%
            for (ReservationInfo r : reservations) {
        %>
        <tr>
            <td><%= r.getReservationId() %></td>
            <td><%= r.getGuestEmail() %></td>
            <td><%= r.getRoomType() %></td>
            <td><%= r.getPrice() %></td>
            <td><%= r.getCheckin() %></td>
            <td><%= r.getCheckout() %></td>
            <td><%= r.getNumGuests() %></td>
            <td><%= r.getSpecialRequests() == null ? "" : r.getSpecialRequests() %></td>
        </tr>
        <%
            }
        %>
    </table>
<%
    }
%>

<div class="links">
    <a href="index.jsp">Home</a>
</div>

</body>
</html>
