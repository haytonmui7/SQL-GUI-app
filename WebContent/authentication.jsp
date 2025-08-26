<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>User Authentication</title>
    <style>
        body {
            background-color: black;
            color: white;
            text-align: center;
            font-family: Arial, sans-serif;
        }
        h1 {
            color: yellow;
        }
        .login-box {
            background-color: #111;
            padding: 30px;
            border-radius: 10px;
            display: inline-block;
            margin-top: 50px;
        }
        input[type="text"], input[type="password"] {
            padding: 10px;
            width: 200px;
            margin: 10px;
            border-radius: 5px;
        }
        input[type="submit"] {
            background-color: green;
            color: white;
            font-weight: bold;
            border: none;
            padding: 10px 20px;
            margin-top: 15px;
            cursor: pointer;
        }
        .error {
            color: red;
            margin-top: 15px;
        }
    </style>
</head>
<body>
    <h1>Welcome to the Spring 2025 Project 4 Enterprise System</h1>
    <div class="login-box">
        <form method="post" action="AuthenticationServlet">
            <div>
                <label>Username:</label><br/>
                <input type="text" name="username" required />
            </div>
            <div>
                <label>Password:</label><br/>
                <input type="password" name="password" required />
            </div>
            <div>
                <input type="submit" value="Login" />
            </div>
        </form>
        <div class="error">
            <%= request.getAttribute("errorMessage") != null ? request.getAttribute("errorMessage") : "" %>
        </div>
    </div>
</body>
</html>
