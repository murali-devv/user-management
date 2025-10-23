<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Edit User</title>
</head>
<body>

	<form action="UpdateUserServlet" method="post">

		USER ID: <input type="text" name="userId"value="<%= request.getParameter("id") %>"><br>
		First Name: <input type="text" name="firstname" required><br>
		Last Name: <input type="text" name="lastname" required><br>
		User Name: <input type="text" name="username" required><br>
		Email: <input type="email" name="email" required><br>
		Password: <input type="password" name="password" required><br>
		Phone Number: <input type="text" name="phonenumber" required><br>

		<button type="submit">Update</button>
	</form>
</body>
</html>