<%@ page isErrorPage="true" contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Error - CNT 4714 Project 4</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #fff0f0;
            color: #2c3e50;
            margin: 40px;
        }
        .box {
            background-color: #ffe5e5;
            border: 2px solid #e74c3c;
            padding: 20px;
            border-radius: 6px;
        }
        h2 {
            color: #c0392b;
        }
        pre {
            background-color: #fff;
            border: 1px solid #ccc;
            padding: 10px;
            font-family: monospace;
            overflow-x: auto;
        }
    </style>
</head>
<body>

    <div class="box">
        <h2>Something went wrong 😢</h2>
        <p>An error occurred while processing your request.</p>

        <h3>Error Message:</h3>
        <pre><%= exception != null ? exception.getMessage() : "Unknown error." %></pre>

        <h3>Stack Trace (Developer Use Only):</h3>
        <pre>
<%
    if (exception != null) {
        exception.printStackTrace(new java.io.PrintWriter(out));
    } else {
        out.println("No exception object found.");
    }
%>
        </pre>

        <p><a href="authentication.jsp">Go back to login</a></p>
    </div>

</body>
</html>
