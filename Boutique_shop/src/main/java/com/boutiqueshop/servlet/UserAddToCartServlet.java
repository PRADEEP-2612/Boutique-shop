package com.boutiqueshop.servlet;

import java.io.IOException;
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


public class UserAddToCartServlet extends HttpServlet {
	private static final long serialVersionUID = 1L; 
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        String userEmail = (String) session.getAttribute("userEmail");
        String productIdStr = req.getParameter("productId");
        int quantity = 1;

        // Validate user login
        if (userEmail == null) {
            session.setAttribute("error", "Please login to add products to cart.");
            resp.sendRedirect("userLogin.jsp");
            return;
        }

        // Validate productId
        int productId;
        try {
            productId = Integer.parseInt(productIdStr);
        } catch (NumberFormatException e) {
            session.setAttribute("error", "Invalid product selected.");
            resp.sendRedirect("userProducts.jsp");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            // Get user ID from email
            int userId = -1;
            String userQuery = "SELECT id FROM users WHERE email=?";
            try (PreparedStatement psUser = con.prepareStatement(userQuery)) {
                psUser.setString(1, userEmail);
                try (ResultSet rs = psUser.executeQuery()) {
                    if (rs.next()) {
                        userId = rs.getInt("id");
                    } else {
                        session.setAttribute("error", "User not found!");
                        resp.sendRedirect("userProducts.jsp");
                        return;
                    }
                }
            }

            // Check if product already in cart
            String checkQuery = "SELECT quantity FROM cart WHERE user_id=? AND product_id=?";
            try (PreparedStatement psCheck = con.prepareStatement(checkQuery)) {
                psCheck.setInt(1, userId);
                psCheck.setInt(2, productId);
                try (ResultSet rs = psCheck.executeQuery()) {
                    if (rs.next()) {
                        // Update quantity if already in cart
                        int existingQty = rs.getInt("quantity");
                        String updateQuery = "UPDATE cart SET quantity=? WHERE user_id=? AND product_id=?";
                        try (PreparedStatement psUpdate = con.prepareStatement(updateQuery)) {
                            psUpdate.setInt(1, existingQty + quantity);
                            psUpdate.setInt(2, userId);
                            psUpdate.setInt(3, productId);
                            psUpdate.executeUpdate();
                        }
                    } else {
                        // Insert new cart record
                        String insertQuery = "INSERT INTO cart (user_id, product_id, quantity) VALUES (?, ?, ?)";
                        try (PreparedStatement psInsert = con.prepareStatement(insertQuery)) {
                            psInsert.setInt(1, userId);
                            psInsert.setInt(2, productId);
                            psInsert.setInt(3, quantity);
                            psInsert.executeUpdate();
                        }
                    }
                }
            }

            session.setAttribute("message", "Product added to cart successfully!");
            resp.sendRedirect("userProducts.jsp");

        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("error", "Error adding to cart: " + e.getMessage());
            resp.sendRedirect("userProducts.jsp");
        }
    }
}
