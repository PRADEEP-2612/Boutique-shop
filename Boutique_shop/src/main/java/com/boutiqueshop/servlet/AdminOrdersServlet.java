package com.boutiqueshop.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.boutiqueshop.model.Order;
import com.boutiqueshop.model.OrderItem;
import com.boutiqueshop.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class AdminOrdersServlet extends HttpServlet {
	private static final long serialVersionUID = 1L; 
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        // Only admin can access
        if (!"admin".equals(session.getAttribute("userRole"))) {
            session.setAttribute("error", "Access denied.");
            resp.sendRedirect("index.jsp");
            return;
        }

        List<Order> orders = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            // 1️⃣ Fetch all orders
            String orderSql = "SELECT * FROM orders ORDER BY id DESC";
            try (PreparedStatement ps = con.prepareStatement(orderSql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Order order = new Order();
                    order.setId(rs.getInt("id"));
                    order.setOrderDate(rs.getTimestamp("order_date"));
                    order.setUserId(rs.getInt("user_id"));
                    order.setPaymentMethod(rs.getString("payment_method"));

                    // 2️⃣ Fetch items for this order
                    String itemSql = "SELECT oi.quantity, oi.price, p.name, p.image_path " +
                                     "FROM order_items oi " +
                                     "JOIN products p ON oi.product_id = p.id " +
                                     "WHERE oi.order_id=?";
                    try (PreparedStatement psItem = con.prepareStatement(itemSql)) {
                        psItem.setInt(1, order.getId());
                        try (ResultSet rsItem = psItem.executeQuery()) {
                            List<OrderItem> items = new ArrayList<>();
                            while (rsItem.next()) {
                                OrderItem item = new OrderItem();
                                item.setName(rsItem.getString("name"));
                                item.setImage(rsItem.getString("image_path") != null
                                        ? rsItem.getString("image_path") : "images/placeholder.png");
                                item.setQuantity(rsItem.getInt("quantity"));
                                item.setPrice(rsItem.getDouble("price"));
                                item.setSubtotal(item.getQuantity() * item.getPrice()); // calculate subtotal
                                items.add(item);
                            }
                            order.setItems(items);
                        }
                    }

                    // 3️⃣ Recalculate total from items
                    double total = 0;
                    for (OrderItem item : order.getItems()) {
                        total += item.getSubtotal();
                    }
                    order.setTotal(total);

                    orders.add(order);
                }
            }

            req.setAttribute("orders", orders);
            req.getRequestDispatcher("adminOrders.jsp").forward(req, resp);

        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("error", "Failed to fetch orders.");
            resp.sendRedirect("index.jsp");
        }
    }
}
