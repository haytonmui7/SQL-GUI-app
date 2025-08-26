<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Accountant Interface</title>
    <style>
        body { background-color: black; color: white; font-family: Arial; }
        h1 { color: yellow; }
        h2 { color: cyan; }
        .container { background-color: #222; padding: 10px; margin-bottom: 15px; }
        .report { margin: 10px 0; }
        .btn { margin: 5px; padding: 5px 10px; font-weight: bold; }
        .submit { background-color: lime; color: black; }
        .clear { background-color: red; color: white; }
        #results {
            background-color: black;
            color: yellow;
            padding: 10px;
            margin-top: 15px;
            border-top: 2px solid yellow;
        }
        pre {
            border: 2px solid red;
            padding: 10px;
            background-color: black;
            color: red;
            font-weight: bold;
            font-family: monospace;
            width: fit-content;
        }
    </style>
</head>
<body>
<h1>Welcome to the Spring 2025 Project 4 Enterprise System</h1>
<h2>A Servlet/JSP-based Multi-tiered Enterprise Application Using A Tomcat Container</h2>
<p>
    You are connected to the Project 4 Enterprise System database as an
    <span style="color:red">accountant-level</span> user.<br>
    Please select the operation you would like to perform from the list below.
</p>

<form action="AccountantServlet" method="post">
    <div class="container">
        <div class="report"><input type="radio" name="report" value="maxStatus" required /> Get The Maximum Status Value Of All Suppliers</div>
        <div class="report"><input type="radio" name="report" value="totalWeight" /> Get The Total Weight Of All Parts</div>
        <div class="report"><input type="radio" name="report" value="totalShipments" /> Get The Total Number of Shipments</div>
        <div class="report"><input type="radio" name="report" value="mostWorkers" /> Get The Name And Number Of Workers Of The Job With The Most Workers</div>
        <div class="report"><input type="radio" name="report" value="supplierStatusList" /> List The Name And Status Of Every Supplier</div>
    </div>
    <button class="btn submit" type="submit">Execute Command</button>
    <button class="btn clear" type="reset">Clear Results</button>
</form>

<div id="results">
    <h3>Execution Results:</h3>
    <pre><%= request.getAttribute("result") != null ? request.getAttribute("result") : "" %></pre>
</div>
</body>
</html>
