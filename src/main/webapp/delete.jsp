<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Delete User</title>
</head>
<body>
    <h3>Are you sure you want to delete this user?</h3>
    <form action="DeleteUserServlet" method="post">
        <input type="hidden" name="userId" value="<%= request.getParameter("userId") %>">
        <input type="submit" value="Yes, Delete">
    </form>
</body>
</html>