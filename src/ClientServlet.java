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

public class ClientServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String sql = request.getParameter("sqlCommand");
        String action = request.getParameter("action");
        String message = "";

        
        if ("Reset Form".equals(action)) {
            request.setAttribute("results", "");
            request.getRequestDispatcher("clientHome.jsp").forward(request, response);
            return;
        } else if ("Clear Results".equals(action)) {
            request.setAttribute("results", "");
            request.getRequestDispatcher("clientHome.jsp").forward(request, response);
            return;
        }

        // Load DB credentials
        Properties props = new Properties();
        InputStream input = getServletContext().getResourceAsStream("/WEB-INF/lib/client.properties");
        if (input == null) {
            request.setAttribute("results", "Error: Unable to load database configuration.");
            request.getRequestDispatcher("clientHome.jsp").forward(request, response);
            return;
        }
        props.load(input);

        String jdbcUrl = props.getProperty("jdbc.url");
        String jdbcUser = props.getProperty("jdbc.user");
        String jdbcPassword = props.getProperty("jdbc.password");
        String jdbcDriver = props.getProperty("jdbc.driver");

        try {
            Class.forName(jdbcDriver);
            Connection conn = DriverManager.getConnection(jdbcUrl, jdbcUser, jdbcPassword);
            Statement stmt = conn.createStatement();

            boolean hasResultSet = stmt.execute(sql);
            StringBuilder resultBuilder = new StringBuilder();

            if (hasResultSet) {
                ResultSet rs = stmt.getResultSet();
                ResultSetMetaData meta = rs.getMetaData();
                int colCount = meta.getColumnCount();

                resultBuilder.append("<table border='1'><tr>");
                for (int i = 1; i <= colCount; i++) {
                    resultBuilder.append("<th>").append(meta.getColumnName(i)).append("</th>");
                }
                resultBuilder.append("</tr>");

                while (rs.next()) {
                    resultBuilder.append("<tr>");
                    for (int i = 1; i <= colCount; i++) {
                        resultBuilder.append("<td>").append(rs.getString(i)).append("</td>");
                    }
                    resultBuilder.append("</tr>");
                }
                resultBuilder.append("</table>");

                rs.close();
            } else {
                int updateCount = stmt.getUpdateCount();
                resultBuilder.append("The statement executed successfully. A total of ")
                             .append(updateCount).append(" row(s) were affected.");
            }

            stmt.close();
            conn.close();

            request.setAttribute("results", resultBuilder.toString());

        } catch (SQLException e) {
            request.setAttribute("results", "SQL Error: " + e.getMessage());
        } catch (Exception e) {
            request.setAttribute("results", "Unexpected Error: " + e.getMessage());
        }

        request.getRequestDispatcher("clientHome.jsp").forward(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect GET to JSP
        response.sendRedirect("clientHome.jsp");
    }
}
