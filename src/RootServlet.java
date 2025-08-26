/* Name: Hayton Mui
Course: CNT 4714 – Spring 2025 – Project Four
Assignment title: A Three-Tier Distributed Web-Based Application
Date: April 23, 2025
*/

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.Properties;

public class RootServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String sqlCommand = request.getParameter("sqlCommand");
        String action = request.getParameter("action");
        StringBuilder output = new StringBuilder();

        if ("Reset Form".equals(action)) {
            request.setAttribute("results", "");
            request.getRequestDispatcher("rootHome.jsp").forward(request, response);
            return;
        }

        try {
            // Load properties
            InputStream input = getServletContext().getResourceAsStream("/WEB-INF/lib/root.properties");
            Properties props = new Properties();
            props.load(input);

            Class.forName(props.getProperty("jdbc.driver"));
            Connection conn = DriverManager.getConnection(
                props.getProperty("jdbc.url"),
                props.getProperty("jdbc.user"),
                props.getProperty("jdbc.password")
            );

            Statement stmt = conn.createStatement();
            boolean hasResult = stmt.execute(sqlCommand);

            if (hasResult) {
                ResultSet rs = stmt.getResultSet();
                ResultSetMetaData rsmd = rs.getMetaData();
                int colCount = rsmd.getColumnCount();

                // Table header
                output.append("<table border='1'><tr>");
                for (int i = 1; i <= colCount; i++) {
                    output.append("<th>").append(rsmd.getColumnName(i)).append("</th>");
                }
                output.append("</tr>");

                // Table rows
                while (rs.next()) {
                    output.append("<tr>");
                    for (int i = 1; i <= colCount; i++) {
                        output.append("<td>").append(rs.getString(i)).append("</td>");
                    }
                    output.append("</tr>");
                }
                output.append("</table>");
                rs.close();
            } else {
                int affected = stmt.getUpdateCount();
                output.append("The statement executed successfully. ")
                      .append("A total of ").append(affected).append(" row(s) were affected.<br>");

                
                String lower = sqlCommand.toLowerCase();
                if (lower.contains("insert into shipments") || lower.contains("update shipments")) {
                    output.append("<br><b>Business Logic Detected! - Updating Supplier Status</b><br>");

                    //update supplier status if any shipments have quantity >= 100
                    String bizQuery = "SELECT DISTINCT s.snum FROM suppliers s JOIN shipments sh ON s.snum = sh.snum WHERE sh.quantity >= 100";
                    Statement logicStmt = conn.createStatement();
                    ResultSet bizRs = logicStmt.executeQuery(bizQuery);

                    int suppliersUpdated = 0;
                    while (bizRs.next()) {
                        String snum = bizRs.getString("snum");
                        int updated = logicStmt.executeUpdate("UPDATE suppliers SET status = status + 5 WHERE snum = '" + snum + "'");
                        if (updated > 0) suppliersUpdated++;
                    }

                    bizRs.close();
                    logicStmt.close();

                    output.append("Business Logic updated ").append(suppliersUpdated).append(" supplier status marks.");
                } else {
                    output.append("<br><b>Business Logic Not Triggered!</b>");
                }
            }

            stmt.close();
            conn.close();

        } catch (Exception e) {
            output.append("<span style='color:red;'>SQL Error: ").append(e.getMessage()).append("</span>");
        }

        request.setAttribute("results", output.toString());
        request.getRequestDispatcher("rootHome.jsp").forward(request, response);
    }
}
