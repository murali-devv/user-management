<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

 <!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Registration</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .container {
            width: 350px;
            background: white;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0px 0px 10px rgba(0, 0, 0, 0.1);
        }
        h2 {
            text-align: center;
        }
        input {
            width: 100%;
            padding: 8px;
            margin: 8px 0;
            border: 1px solid #ccc;
            border-radius: 5px;
        }
        button {
            width: 100%;
            padding: 10px;
            background: blue;
            color: white;
            border: none;
            cursor: pointer;
            border-radius: 5px;
        }
        button:hover {
            background: darkblue;
        }
    </style>
</head>
<body>

    <div class="container">
        <h2>User Registration</h2>
        <form action="Register" method="post">
            <label for="firstname">First Name:</label>
            <input type="text" id="firstname" name="firstname" required>
            
            <label for="lastname">Last Name:</label>
            <input type="text" id="lastname" name="lastname" required>
  
            <label for="username">User Name:</label>
            <input type="text" id="username" name="username" required>
            
            <label for="email">Email:</label>
            <input type="email" id="email" name="email" required>
            
            <label for="phone">Phone:</label>
            <input type="text" id="phone" name="phone" required>
            
            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required>
            
            
            <button type="submit">Register</button>
        </form>
    </div>

</body>
</html>
 

<!--  
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Registration</title>
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
</head>
<body>
    <div class="container mt-5">
        <div class="card">
            <div class="card-body">
                <h2 class="text-center">User Registration</h2>
                <form id="registrationForm" action="Register" method="post">
                    <div class="form-group">
                        <label for="firstname">First Name:</label>
                        <input type="text" class="form-control" id="firstname" name="firstname" required>
                    </div>
                    <div class="form-group">
                        <label for="lastname">Last Name:</label>
                        <input type="text" class="form-control" id="lastname" name="lastname" required>
                    </div>
                    <div class="form-group">
                        <label for="username">User Name:</label>
                        <input type="text" class="form-control" id="username" name="username" required>
                        <small id="usernameFeedback" class="text-danger"></small>
                    </div>
                    <div class="form-group">
                        <label for="email">Email:</label>
                        <input type="email" class="form-control" id="email" name="email" required>
                    </div>
                    <div class="form-group">
                        <label for="phone">Phone:</label>
                        <input type="text" class="form-control" id="phone" name="phone" required>
                        <small id="phoneFeedback" class="text-danger"></small>
                    </div>
                    <div class="form-group">
                        <label for="password">Password:</label>
                        <input type="password" class="form-control" id="password" name="password" required>
                        <small id="passwordFeedback" class="text-danger"></small>
                    </div>
                    <button type="submit" class="btn btn-primary btn-block">Register</button>
                </form>
            </div>
        </div>
    </div>

    <script>
        $(document).ready(function() {
            $("#username").on("blur", function() {
                var username = $(this).val();
                if (username.length > 0) {
                    $.ajax({
                        url: "CheckUsernameServlet",
                        type: "POST",
                        data: { username: username },
                        success: function(response) {
                            if (response === "exists") {
                                $("#usernameFeedback").text("Username already taken!");
                                $("#username").addClass("is-invalid");
                            } else {
                                $("#usernameFeedback").text("");
                                $("#username").removeClass("is-invalid");
                            }
                        }
                    });
                }
            });

            $("#phone").on("input", function() {
                var phone = $(this).val();
                if (!/^\d{0,10}$/.test(phone)) {
                    $("#phoneFeedback").text("Phone number must not exceed 10 digits.");
                    $("#phone").addClass("is-invalid");
                } else {
                    $("#phoneFeedback").text("");
                    $("#phone").removeClass("is-invalid");
                }
            });

            $("#password").on("input", function() {
                var password = $(this).val();
                var passwordRegex = /^(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{1,12}$/;
                if (!passwordRegex.test(password)) {
                    $("#passwordFeedback").text("Password must be 6-12 characters, include one uppercase letter, one number, and one special character.");
                    $("#password").addClass("is-invalid");
                } else {
                    $("#passwordFeedback").text("");
                    $("#password").removeClass("is-invalid");
                }
            });

           
    </script>
</body>
</html>
-->

