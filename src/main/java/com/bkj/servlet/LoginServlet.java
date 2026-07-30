package com.bkj.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Database connection details
    private static final String URL = "jdbc:mysql://localhost:3306/car_rental";
    private static final String USER = "root";          // <-- apna MySQL username likho
    private static final String PASSWORD = "root";      // <-- apna MySQL password likho

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            // Query to check user credentials
            String sql = "SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // ✅ Login successful
                HttpSession session = request.getSession();
                session.setAttribute("userName", rs.getString("fullname"));
                session.setAttribute("userEmail", rs.getString("email"));

                // Redirect to home or dashboard
                response.sendRedirect("index.html");
                out.println("<h2 style='color:green;text-align:center;'>Login Successful!</h2>");
            } else {
                // ❌ Invalid login
                out.println("<script type='text/javascript'>");
                out.println("alert('Invalid Email or Password!');");
                out.println("location='login1.jsp';");
                out.println("</script>");
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}
