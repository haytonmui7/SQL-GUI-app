/* 
Name: Hayton Mui
Course: CNT 4714 – Spring 2025 – Project Four
Assignment title: A Three-Tier Distributed Web-Based Application
Date: April 23, 2025
*/

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;
import java.util.*;

public class AuthenticationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username").trim();
        String password = request.getParameter("password").trim();

        Properties props = new Properties();
        InputStream in = getServletContext().getResourceAsStream("/WEB-INF/system.properties");

        if (in == null) {
            request.setAttribute("errorMessage", "System configuration not found.");
            request.getRequestDispatcher("authentication.jsp").forward(request, response);
            return;
        }

        props.load(in);

        String dbURL = props.getProperty("jdbc.url");
        String dbUser = props.getProperty("jdbc.user");
        String dbPass = props.getProperty("jdbc.password");
        String dbDriver = props.getProperty("jdbc.driver");

        try {
            Class.forName(dbDriver);
            Connection conn = DriverManager.getConnection(dbURL, dbUser, dbPass);

            PreparedStatement stmt = conn.prepareStatement(
            	    "SELECT * FROM usercredentials WHERE login_username = ? AND login_password = ?");

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String role = username.toLowerCase();
                switch (role) {
                    case "root":
                        response.sendRedirect("rootHome.jsp");
                        break;
                    case "client":
                        response.sendRedirect("clientHome.jsp");
                        break;
                    case "dataentry":
                        response.sendRedirect("dataEntryHome.jsp");
                        break;
                    case "theaccountant":
                        response.sendRedirect("accountantHome.jsp");
                        break;
                    default:
                        request.setAttribute("errorMessage", "Unknown user role.");
                        request.getRequestDispatcher("authentication.jsp").forward(request, response);
                }
            } else {
                request.setAttribute("errorMessage", "Invalid username or password.");
                request.getRequestDispatcher("authentication.jsp").forward(request, response);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            request.setAttribute("errorMessage", "Error: " + e.getMessage());
            request.getRequestDispatcher("authentication.jsp").forward(request, response);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect GET requests to login page
        response.sendRedirect("authentication.jsp");
    }
}
