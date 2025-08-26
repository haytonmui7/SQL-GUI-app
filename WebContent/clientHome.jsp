<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Project 4 - Client User</title>
    <style>
        body {
            background-color: black;
            color: white;
            font-family: Arial, sans-serif;
            text-align: center;
        }
        h1 {
            color: red;
        }
        h2 {
            color: cyan;
        }
        textarea {
            background-color: blue;
            color: white;
            width: 80%;
            height: 250px;
            font-size: 16px;
        }
        .btn {
            padding: 10px;
            margin: 10px;
            font-weight: bold;
            font-size: 14px;
        }
        .execute { background-color: lime; }
        .reset { background-color: red; color: white; }
        .clear { background-color: yellow; color: black; }
        #results {
            margin-top: 30px;
            border-top: 1px solid white;
            padding-top: 10px;
        }
    </style>
</head>
<body>
    <h1>Welcome to the Spring 2025 Project 4 Enterprise System</h1>
    <h2>A Servlet/JSP-based Multi-tiered Enterprise Application Using A Tomcat Container</h2>
    <p>You are connected to the Project 4 Enterprise System database as a <span style="color:red;">client-level</span> user.</p>
    <p>Please enter any SQL query or update command in the box below.</p>

    <form method="post" action="ClientServlet">
        <textarea name="sqlCommand"></textarea><br>
        <input class="btn execute" type="submit" name="action" value="Execute Command">
        <input class="btn reset" type="reset" value="Reset Form">
        <input class="btn clear" type="submit" name="action" value="Clear Results">
    </form>

    <div id="results">
        <h3>Execution Results:</h3>
        <pre><%= request.getAttribute("results") != null ? request.getAttribute("results") : "" %></pre>
    </div>
</body>
</html>
