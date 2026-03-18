<%@ page contentType="text/html;charset=UTF-8" language="java" %> 
<html>
<head><title>Search Rooms</title></head>
<body>
<center>
    <h2>Search Rooms</h2>

    <form action="SearchRoomsServlet" method="POST">
        Room Type:
        <input type="text" name="roomType" required />
        <br><br>
        <input type="submit" value="Search" />
    </form>

    <br>
    <a href="index.jsp">Back Home</a>
</center>
</body>
</html>
