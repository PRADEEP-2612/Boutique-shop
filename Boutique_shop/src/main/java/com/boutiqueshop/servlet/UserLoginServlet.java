package com.boutiqueshop.servlet;

import java.io.IOException;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.boutiqueshop.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class UserLoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return password; // fallback
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession();

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        if (email == null || email.isEmpty() || password == null || password.isEmpty()) {
            session.setAttribute("loginError", "Email and password are required!");
            resp.sendRedirect("userLogin.jsp");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            String hashed = hashPassword(password);
            String query = "SELECT id, name, role FROM users WHERE email=? AND password=?";
            try (PreparedStatement ps = con.prepareStatement(query)) {
                ps.setString(1, email);
                ps.setString(2, hashed);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        // ✅ Login success
                        int id = rs.getInt("id");
                        String name = rs.getString("name");
                        String role = rs.getString("role");

                        session.setAttribute("userId", id);
                        session.setAttribute("userName", name);
                        session.setAttribute("userRole", role);

                        // ✅ Redirect based on role
                        if ("admin".equalsIgnoreCase(role)) {
                            resp.sendRedirect("adminDashboard.jsp");
                        } else {
                            resp.sendRedirect("userDashboard.jsp");
                        }
                    } else {
                        // ❌ Invalid credentials
                        session.setAttribute("loginError", "Invalid email or password!");
                        resp.sendRedirect("userLogin.jsp");
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("loginError", "Database error: " + e.getMessage());
            resp.sendRedirect("userLogin.jsp");
        }
    }
}
