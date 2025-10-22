package com.boutiqueshop.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.boutiqueshop.model.CartItem;
import com.boutiqueshop.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class ConfirmOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @SuppressWarnings("unchecked") // suppress unchecked cast warning
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null) {
            response.sendRedirect("cart");
            return;
        }

        Object cartObj = session.getAttribute("cart");
        List<CartItem> cart;
        if (cartObj instanceof List<?>) {
            cart = (List<CartItem>) cartObj;
        } else {
            cart = new ArrayList<>();
        }

        if (cart.isEmpty()) {
            response.sendRedirect("cart");
            return;
        }

        String paymentMethod = request.getParameter("paymentMethod");
        String userEmail = (String) session.getAttribute("userEmail");

        if (paymentMethod == null || paymentMethod.isEmpty()) {
            session.setAttribute("error", "Please select a payment method.");
            response.sendRedirect("cart");
            return;
        }

        double totalAmount = cart.stream().mapToDouble(CartItem::getSubtotal).sum();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO orders (user_email, payment_method, total_amount) VALUES (?, ?, ?)")) {

            ps.setString(1, userEmail);
            ps.setString(2, paymentMethod);
            ps.setDouble(3, totalAmount);
            ps.executeUpdate();

            // Clear cart
            session.removeAttribute("cart");

            // Forward to success page
            request.setAttribute("total", totalAmount);
            request.setAttribute("paymentMethod", paymentMethod);
            request.getRequestDispatcher("orderSuccess.jsp").forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Database Error");
        }
    }
}
