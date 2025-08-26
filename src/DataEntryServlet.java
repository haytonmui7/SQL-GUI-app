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


public class DataEntryServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String message = "";

        Properties props = new Properties();
        InputStream input = getServletContext().getResourceAsStream("/WEB-INF/lib/dataentry.properties");
        props.load(input);

        String jdbcUrl = props.getProperty("jdbc.url");
        String jdbcUser = props.getProperty("jdbc.user");
        String jdbcPassword = props.getProperty("jdbc.password");
        String jdbcDriver = props.getProperty("jdbc.driver");

        try {
            Class.forName(jdbcDriver);
            Connection conn = DriverManager.getConnection(jdbcUrl, jdbcUser, jdbcPassword);

            PreparedStatement pstmt;

            switch (action) {
                case "suppliers":
                    pstmt = conn.prepareStatement("INSERT INTO suppliers (snum, sname, status, city) VALUES (?, ?, ?, ?)");
                    pstmt.setString(1, request.getParameter("snum"));
                    pstmt.setString(2, request.getParameter("sname"));
                    pstmt.setInt(3, Integer.parseInt(request.getParameter("status")));
                    pstmt.setString(4, request.getParameter("city"));
                    pstmt.executeUpdate();
                    message = "New suppliers record: (" + request.getParameter("snum") + ", " +
                              request.getParameter("sname") + ", " + request.getParameter("status") + ", " +
                              request.getParameter("city") + ") – successfully entered into database.";
                    pstmt.close();
                    break;

                case "parts":
                    pstmt = conn.prepareStatement("INSERT INTO parts (pnum, pname, color, weight, city) VALUES (?, ?, ?, ?, ?)");
                    pstmt.setString(1, request.getParameter("pnum"));
                    pstmt.setString(2, request.getParameter("pname"));
                    pstmt.setString(3, request.getParameter("color"));
                    pstmt.setDouble(4, Double.parseDouble(request.getParameter("weight")));
                    pstmt.setString(5, request.getParameter("city"));
                    pstmt.executeUpdate();
                    message = "New parts record: (" + request.getParameter("pnum") + ", " +
                              request.getParameter("pname") + ", " + request.getParameter("color") + ", " +
                              request.getParameter("weight") + ", " + request.getParameter("city") +
                              ") – successfully entered into database.";
                    pstmt.close();
                    break;

                case "jobs":
                    pstmt = conn.prepareStatement("INSERT INTO jobs (jnum, jname, numworkers, city) VALUES (?, ?, ?, ?)");
                    pstmt.setString(1, request.getParameter("jnum"));
                    pstmt.setString(2, request.getParameter("jname"));
                    pstmt.setInt(3, Integer.parseInt(request.getParameter("numworkers")));
                    pstmt.setString(4, request.getParameter("city"));
                    pstmt.executeUpdate();
                    message = "New jobs record: (" + request.getParameter("jnum") + ", " +
                              request.getParameter("jname") + ", " + request.getParameter("numworkers") + ", " +
                              request.getParameter("city") + ") – successfully entered into database.";
                    pstmt.close();
                    break;

                case "shipments":
                    String snum = request.getParameter("snumShip");
                    String pnum = request.getParameter("pnumShip");
                    String jnum = request.getParameter("jnumShip");
                    int quantity = Integer.parseInt(request.getParameter("quantity"));

                    pstmt = conn.prepareStatement("INSERT INTO shipments (snum, pnum, jnum, quantity) VALUES (?, ?, ?, ?)");
                    pstmt.setString(1, snum);
                    pstmt.setString(2, pnum);
                    pstmt.setString(3, jnum);
                    pstmt.setInt(4, quantity);
                    pstmt.executeUpdate();
                    pstmt.close();

                    message = "New shipments record: (" + snum + ", " + pnum + ", " + jnum + ", " + quantity +
                              ") – successfully entered into database.";

                    if (quantity >= 100) {
                        PreparedStatement update = conn.prepareStatement("UPDATE suppliers SET status = status + 5 WHERE snum = ?");
                        update.setString(1, snum);
                        update.executeUpdate();
                        update.close();
                        message += " Business logic triggered.";
                    }
                    break;
            }

            conn.close();
            request.setAttribute("results", message);

        } catch (Exception e) {
            request.setAttribute("results", "Error: " + e.getMessage());
        }

        request.getRequestDispatcher("dataEntryHome.jsp").forward(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("dataEntryHome.jsp");
    }
}
