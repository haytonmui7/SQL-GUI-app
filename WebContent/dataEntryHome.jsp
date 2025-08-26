<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Data Entry Interface</title>
    <style>
        body { background-color: black; color: white; font-family: Arial; }
        h1 { color: yellow; }
        h2 { color: cyan; }
        fieldset { border: 2px solid yellow; padding: 10px; margin-bottom: 15px; }
        legend { font-weight: bold; color: yellow; }
        label { display: inline-block; width: 80px; }
        input[type="text"] { margin: 5px; padding: 4px; }
        .btn { margin: 5px; padding: 5px 10px; font-weight: bold; }
        .submit { background-color: lime; color: black; }
        .clear { background-color: red; color: white; }
        #results { background-color: black; color: yellow; padding: 10px; margin-top: 15px; border-top: 2px solid yellow; }
    </style>
</head>
<body>
<h1>Welcome to the Spring 2025 Project 4 Enterprise System</h1>
<h2>Data Entry Application</h2>
<p>You are connected to the Project 4 Enterprise System database as a <span style="color:red">data-entry-level</span> user.<br>Enter the data values in a form below to add a new record to the corresponding database table.</p>

<form action="DataEntryServlet" method="post">
    <!-- Suppliers Form -->
    <fieldset>
        <legend>Suppliers Record Insert</legend>
        <label>snum:</label><input name="snum" type="text" />
        <label>sname:</label><input name="sname" type="text" />
        <label>status:</label><input name="status" type="text" />
        <label>city:</label><input name="city" type="text" />
        <br>
        <button class="btn submit" name="action" value="suppliers">Enter Supplier Record Into Database</button>
        <button class="btn clear" type="reset">Clear Data and Results</button>
    </fieldset>

    <!-- Parts Form -->
    <fieldset>
        <legend>Parts Record Insert</legend>
        <label>pnum:</label><input name="pnum" type="text" />
        <label>pname:</label><input name="pname" type="text" />
        <label>color:</label><input name="color" type="text" />
        <label>weight:</label><input name="weight" type="text" />
        <label>city:</label><input name="city" type="text" />
        <br>
        <button class="btn submit" name="action" value="parts">Enter Part Record Into Database</button>
        <button class="btn clear" type="reset">Clear Data and Results</button>
    </fieldset>

    <!-- Jobs Form -->
    <fieldset>
        <legend>Jobs Record Insert</legend>
        <label>jnum:</label><input name="jnum" type="text" />
        <label>jname:</label><input name="jname" type="text" />
        <label>numworkers:</label><input name="numworkers" type="text" />
        <label>city:</label><input name="city" type="text" />
        <br>
        <button class="btn submit" name="action" value="jobs">Enter Job Record Into Database</button>
        <button class="btn clear" type="reset">Clear Data and Results</button>
    </fieldset>

    <!-- Shipments Form -->
    <fieldset>
        <legend>Shipments Record Insert</legend>
        <label>snum:</label><input name="snumShip" type="text" />
        <label>pnum:</label><input name="pnumShip" type="text" />
        <label>jnum:</label><input name="jnumShip" type="text" />
        <label>quantity:</label><input name="quantity" type="text" />
        <br>
        <button class="btn submit" name="action" value="shipments">Enter Shipment Record Into Database</button>
        <button class="btn clear" type="reset">Clear Data and Results</button>
    </fieldset>
</form>

<%
    String result = (String) request.getAttribute("results");
    if (result != null && !result.trim().isEmpty()) {
%>
    <div id="results">
        <h3>Execution Results:</h3>
        <pre><%= result %></pre>
    </div>
<%
    }
%>
</body>
</html>
