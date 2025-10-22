package com.boutiqueshop.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.boutiqueshop.model.CartItem;
import com.boutiqueshop.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class AddToCartServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @SuppressWarnings("unchecked")
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        // Get cart safely
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }

        // Get product ID from request
        String productIdParam = req.getParameter("productId");
        if (productIdParam == null) {
            session.setAttribute("error", "No product selected.");
            resp.sendRedirect("products");
            return;
        }

        int productId;
        try {
            productId = Integer.parseInt(productIdParam);
        } catch (NumberFormatException e) {
            session.setAttribute("error", "Invalid product ID.");
            resp.sendRedirect("products");
            return;
        }

        // Fetch product details from DB
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM products WHERE id = ?")) {

            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                String imagePath = rs.getString("image_path") != null ? rs.getString("image_path") : "images/placeholder.png";

                // Check if product already in cart
                boolean found = false;
                for (CartItem item : cart) {
                    if (item.getProductId() == productId) {
                        item.setQuantity(item.getQuantity() + 1);
                        item.setSubtotal(item.getPrice() * item.getQuantity()); // ✅ fixed
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    cart.add(new CartItem(productId, name, price, imagePath, 1));
                }

                session.setAttribute("cart", cart);
                session.setAttribute("message", "Product added to cart!");

            } else {
                session.setAttribute("error", "Product not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("error", "Error adding product to cart.");
        }

        // Redirect back to products page
        resp.sendRedirect("products");
    }
}
