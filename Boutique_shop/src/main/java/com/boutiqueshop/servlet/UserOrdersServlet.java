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


public class UserOrdersServlet extends HttpServlet {
	private static final long serialVersionUID = 1L; 
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            resp.sendRedirect("userLogin.jsp");
            return;
        }

        List<Order> orders = new ArrayList<>();

        String orderSql = "SELECT * FROM orders WHERE user_id=? ORDER BY order_date DESC";
        String itemsSql = "SELECT oi.*, p.name, p.image_path FROM order_items oi " +
                          "JOIN products p ON oi.product_id=p.id WHERE oi.order_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement psOrders = con.prepareStatement(orderSql)) {

            psOrders.setInt(1, userId);
            ResultSet rsOrders = psOrders.executeQuery();

            while (rsOrders.next()) {
                Order order = new Order();
                order.setId(rsOrders.getInt("id"));
                order.setOrderDate(rsOrders.getTimestamp("order_date"));
                order.setTotal(rsOrders.getDouble("total"));
                order.setPaymentMethod(rsOrders.getString("payment_method"));
                order.setUserId(userId);

                // Fetch order items
                List<OrderItem> items = new ArrayList<>();
                try (PreparedStatement psItems = con.prepareStatement(itemsSql)) {
                    psItems.setInt(1, order.getId());
                    ResultSet rsItems = psItems.executeQuery();
                    while (rsItems.next()) {
                        OrderItem item = new OrderItem();
                        item.setProductId(rsItems.getInt("product_id"));
                        item.setName(rsItems.getString("name"));
                        item.setPrice(rsItems.getDouble("price"));
                        item.setQuantity(rsItems.getInt("quantity"));
                        item.setImage(rsItems.getString("image_path") != null
                                ? rsItems.getString("image_path")
                                : "images/placeholder.png");
                        items.add(item);
                    }
                }
                order.setItems(items);
                orders.add(order);
            }

            req.setAttribute("orders", orders);
            req.getRequestDispatcher("userOrders.jsp").forward(req, resp);

        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("error", "Failed to fetch orders.");
            resp.sendRedirect("userDashboard.jsp");
        }
    }
}
