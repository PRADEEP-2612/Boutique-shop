package com.boutiqueshop.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.boutiqueshop.model.CartItem;
import com.boutiqueshop.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class CheckoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        // Type-safe retrieval of cart
        List<CartItem> cart = new ArrayList<>();
        Object cartObj = session.getAttribute("cart");
        if (cartObj instanceof List<?>) {
            for (Object o : (List<?>) cartObj) {
                if (o instanceof CartItem) {
                    cart.add((CartItem) o);
                }
            }
        }

        if (cart.isEmpty()) {
            session.setAttribute("error", "Your cart is empty!");
            resp.sendRedirect("cart.jsp");
            return;
        }

        String paymentMethod = req.getParameter("paymentMethod");
        if (paymentMethod == null || paymentMethod.isEmpty()) {
            session.setAttribute("error", "Please select a payment method.");
            resp.sendRedirect("cart.jsp");
            return;
        }

        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) userId = -1; // guest

        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // Calculate total
            double total = cart.stream().mapToDouble(CartItem::getSubtotal).sum();

            // Insert order
            String orderSql = "INSERT INTO orders (order_date, total, user_id, payment_method) VALUES (?, ?, ?, ?)";
            int orderId;
            try (PreparedStatement psOrder = con.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS)) {
                psOrder.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
                psOrder.setDouble(2, total);
                psOrder.setInt(3, userId);
                psOrder.setString(4, paymentMethod);
                psOrder.executeUpdate();

                try (ResultSet rsKeys = psOrder.getGeneratedKeys()) {
                    if (rsKeys.next()) orderId = rsKeys.getInt(1);
                    else throw new SQLException("Failed to retrieve order ID.");
                }
            }

            // Insert order items
            String itemSql = "INSERT INTO order_items (order_id, product_id, quantity, price) VALUES (?, ?, ?, ?)";
            try (PreparedStatement psItem = con.prepareStatement(itemSql)) {
                for (CartItem item : cart) {
                    psItem.setInt(1, orderId);
                    psItem.setInt(2, item.getProductId());
                    psItem.setInt(3, item.getQuantity());
                    psItem.setDouble(4, item.getPrice());
                    psItem.addBatch();
                }
                psItem.executeBatch();
            }

            con.commit();

            session.removeAttribute("cart");
            req.setAttribute("total", total);
            req.setAttribute("paymentMethod", paymentMethod);
            req.getRequestDispatcher("orderSuccess.jsp").forward(req, resp);

        } catch (SQLException e) {
            e.printStackTrace();
            if (con != null) {
                try { con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
            session.setAttribute("error", "Failed to place order. Please try again.");
            resp.sendRedirect("cart.jsp");
        } finally {
            if (con != null) {
                try { con.setAutoCommit(true); con.close(); } catch (SQLException ignored) {}
            }
        }
    }
}
