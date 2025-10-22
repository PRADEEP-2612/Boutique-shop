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

public class UserRegistrationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // SHA-256 password hashing
    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return password;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession();

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        if (name == null || email == null || phone == null || password == null || confirmPassword == null ||
            name.trim().isEmpty() || email.trim().isEmpty() || phone.trim().isEmpty() ||
            password.trim().isEmpty() || confirmPassword.trim().isEmpty()) {

            session.setAttribute("userError", "All fields are required!");
            resp.sendRedirect(req.getContextPath() + "/userRegister.jsp");
            return;
        }

        if (!password.equals(confirmPassword)) {
            session.setAttribute("userError", "Passwords do not match!");
            resp.sendRedirect(req.getContextPath() + "/userRegister.jsp");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            // Check if email already exists
            String checkQuery = "SELECT id FROM users WHERE email=?";
            try (PreparedStatement ps = con.prepareStatement(checkQuery)) {
                ps.setString(1, email);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        session.setAttribute("userError", "Email already registered! Please login.");
                        resp.sendRedirect(req.getContextPath() + "/userRegister.jsp");
                        return;
                    }
                }
            }

            // Hash the password
            String hashedPassword = hashPassword(password);

            // Insert new user with role 'user'
            String insertQuery = "INSERT INTO users(name, email, phone, password, role) VALUES (?, ?, ?, ?, 'user')";
            try (PreparedStatement ps = con.prepareStatement(insertQuery)) {
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, phone);
                ps.setString(4, hashedPassword);

                int rowsInserted = ps.executeUpdate();
                if (rowsInserted > 0) {
                    session.setAttribute("userSuccess", "Registration successful! Please login.");
                    resp.sendRedirect(req.getContextPath() + "/userLogin.jsp");
                } else {
                    session.setAttribute("userError", "Registration failed. Try again.");
                    resp.sendRedirect(req.getContextPath() + "/userRegister.jsp");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("userError", "Registration failed: " + e.getMessage());
            resp.sendRedirect(req.getContextPath() + "/userRegister.jsp");
        }
    }
}
