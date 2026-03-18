<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login to Your Account</title>
    <style>
        body { background-color: #F0F0F0; }
        .error { color: red; font-weight: bold; }
    </style>
</head>
<body>
    <center>
        <h2>Login to Your Account</h2>

        <% 
            String error = (String) request.getAttribute("error");
            if (error != null) { 
        %>
            <p class="error"><%= error %></p>
        <% } %>

        <form action="LoginServlet" method="POST">
            <table>
                <tr>
                    <td>Enter username:</td>
                    <td><input type="text" name="username" size="30" /></td>
                </tr>
                <tr>
                    <td>Enter password:</td>
                    <td><input type="password" name="password" size="30" /></td>
                </tr>
                <tr>
                    <td colspan="2">
                        <input type="submit" value="Login" />
                    </td>
                </tr>
            </table>
        </form>
    </center>
</body>
</html>
