package com.boutiqueshop.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.boutiqueshop.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class OrdersServlet extends HttpServlet {
	private static final long serialVersionUID = 1L; 
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<Map<String, Object>> orders = new ArrayList<>();  // To store all orders

        try (Connection con = DBConnection.getConnection()) {

            // Fetch all orders from the orders table
            String orderQuery = "SELECT * FROM orders ORDER BY order_date DESC";
            try (Statement stmt = con.createStatement();
                 ResultSet rs = stmt.executeQuery(orderQuery)) {

                while (rs.next()) {
                    Map<String, Object> order = new HashMap<>();
                    int orderId = rs.getInt("id");
                    order.put("id", orderId);
                    order.put("order_date", rs.getTimestamp("order_date"));
                    order.put("total", rs.getDouble("total"));

                    // Fetch the items for this order
                    List<Map<String, Object>> items = new ArrayList<>();
                    String itemQuery = "SELECT oi.quantity, oi.price, p.name, p.image_path " +
                            "FROM order_items oi JOIN products p ON oi.product_id = p.id " +
                            "WHERE oi.order_id = ?";
                    try (PreparedStatement psItem = con.prepareStatement(itemQuery)) {
                        psItem.setInt(1, orderId);
                        try (ResultSet rsItem = psItem.executeQuery()) {
                            while (rsItem.next()) {
                                Map<String, Object> item = new HashMap<>();
                                item.put("name", rsItem.getString("name"));
                                item.put("image", rsItem.getString("image_path"));
                                item.put("quantity", rsItem.getInt("quantity"));
                                item.put("price", rsItem.getDouble("price"));
                                items.add(item);
                            }
                        }
                    }

                    // Add the items to the order
                    order.put("items", items);
                    orders.add(order);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            req.getSession().setAttribute("error", "Failed to load orders.");
        }

        // Set the orders as a request attribute to be used in the JSP
        req.setAttribute("orders", orders);

        // Forward the request to orders.jsp for rendering
        req.getRequestDispatcher("orders.jsp").forward(req, resp);
    }
}
