<%@ page session="true" %>
<%
    String username = (String) session.getAttribute("username");
    String role = (String) session.getAttribute("role");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Hotel Management System</title>
    <style>
        body{
            font-family: Arial;
            text-align:center;
            background:#f4f4f4;
        }

        .container{
            margin-top:100px;
        }

        a{
            display:block;
            margin:15px;
            padding:12px;
            background:#2c7be5;
            color:white;
            width:250px;
            margin-left:auto;
            margin-right:auto;
            text-decoration:none;
            border-radius:6px;
        }

        a:hover{
            background:#1a5dcc;
        }

        .user{
            margin-bottom:20px;
            font-weight:bold;
        }
    </style>
</head>

<body>

<div class="container">

<h1>Hotel Management System</h1>

<% if(username != null){ %>
    <div class="user">
        Logged in as: <%= username %> (<%= role %>)
    </div>
<% } %>

<a href="SearchRooms.jsp">Search Rooms</a>

<a href="reservation.jsp">Make Reservation</a>

<% if(username == null){ %>
    <a href="login.jsp">Login</a>
<% } %>

<% if("manager".equalsIgnoreCase(role)){ %>
    <a href="ViewAllReservationsServlet">View All Reservations</a>
<% } %>

<% if(username != null){ %>
    <a href="LogoutServlet">Logout</a>
<% } %>

</div>

</body>
</html>