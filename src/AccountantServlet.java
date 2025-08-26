import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.*;

/* Name: Hayton Mui
Course: CNT 4714 – Spring 2025 – Project Four
Assignment title: A Three-Tier Distributed Web-Based Application
Date: April 23, 2025
*/

public class AccountantServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String reportType = request.getParameter("report");
        StringBuilder result = new StringBuilder();

        Properties props = new Properties();
        InputStream input = getServletContext().getResourceAsStream("/WEB-INF/lib/accountant.properties");
        props.load(input);

        String jdbcUrl = props.getProperty("jdbc.url");
        String jdbcUser = props.getProperty("jdbc.user");
        String jdbcPassword = props.getProperty("jdbc.password");
        String jdbcDriver = props.getProperty("jdbc.driver");

        try {
            Class.forName(jdbcDriver);
            Connection conn = DriverManager.getConnection(jdbcUrl, jdbcUser, jdbcPassword);
            Statement stmt = conn.createStatement();
            ResultSet rs;

            switch (reportType) {
                case "maxStatus":
                    rs = stmt.executeQuery("SELECT MAX(status) AS max_status FROM suppliers");
                    if (rs.next()) {
                        result.append("Maximum_Status_Of_All_Suppliers\n");
                        result.append(rs.getInt("max_status")).append("\n");
                    }
                    break;

                case "totalWeight":
                    rs = stmt.executeQuery("SELECT SUM(weight) AS total_weight FROM parts");
                    if (rs.next()) {
                        result.append("Total_Weight_Of_All_Parts\n");
                        result.append(rs.getDouble("total_weight")).append("\n");
                    }
                    break;

                case "totalShipments":
                    rs = stmt.executeQuery("SELECT COUNT(*) AS total_shipments FROM shipments");
                    if (rs.next()) {
                        result.append("Total_Number_Of_Shipments\n");
                        result.append(rs.getInt("total_shipments")).append("\n");
                    }
                    break;

                case "mostWorkers":
                    rs = stmt.executeQuery("SELECT jname, numworkers FROM jobs ORDER BY numworkers DESC LIMIT 1");
                    if (rs.next()) {
                        result.append("jname\t|\tnumworkers\n");
                        result.append(rs.getString("jname")).append("\t|\t")
                              .append(rs.getInt("numworkers")).append("\n");
                    }
                    break;

                case "supplierStatusList":
                    rs = stmt.executeQuery("SELECT sname, status FROM suppliers");
                    result.append("sname\t|\tstatus\n");
                    while (rs.next()) {
                        result.append(rs.getString("sname")).append("\t|\t")
                              .append(rs.getInt("status")).append("\n");
                    }
                    break;

                default:
                    result.append("Unknown report type.");
            }

            stmt.close();
            conn.close();
            request.setAttribute("result", result.toString());

        } catch (Exception e) {
            request.setAttribute("result", "Error: " + e.getMessage());
        }

        request.getRequestDispatcher("accountantHome.jsp").forward(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("accountantHome.jsp");
    }
}
