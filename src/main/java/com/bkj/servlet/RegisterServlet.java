package com.bkj.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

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

        String fullname = request.getParameter("fullname");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            // Insert query
            String sql = "INSERT INTO users (fullname, phone, email, password) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, fullname);
            ps.setString(2, phone);
            ps.setString(3, email);
            ps.setString(4, password);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                out.println("<h2 style='color:green;text-align:center;'>Registration Successful!</h2>");
                out.println("<a href='login1.jsp' style='display:block;text-align:center;'>Go to Login Page</a>");
            } else {
                out.println("<h2 style='color:red;text-align:center;'>Registration Failed! Try Again.</h2>");
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}
