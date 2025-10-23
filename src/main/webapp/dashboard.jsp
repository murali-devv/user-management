<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.sql.*, java.util.*" %>
<%@ page import="jakarta.servlet.http.*" %>

<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>
</head>
<body>
    <h2>User List</h2>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>First Name</th>
            <th>Last Name</th>
            <th>User Name</th>
            <th>Email</th>
            <th>Password</th>
            <th>Phone Number</th>
            <th>Actions</th>
        </tr>
        <%
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/b47", "root", "Murali@028");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM userDetails2");
            while (rs.next()) {
        %>
        <tr>
            <td><%= rs.getInt("userId") %></td>
            <td><%= rs.getString("firstname") %></td>
            <td><%= rs.getString("lastname") %></td>
            <td><%= rs.getString("username") %></td>
            <td><%= rs.getString("email") %></td>
            <td><%= rs.getString("passwords") %></td>
            <td><%= rs.getString("phone") %></td>
            <td>
                <a href="edit.jsp?id=<%= rs.getInt("userId") %>">Edit</a>
                <a href="DeleteUserServlet?id=<%= rs.getInt("userId") %>">Delete</a>
            </td>
        </tr>
        <% } %>
    </table>
</body>
</html>