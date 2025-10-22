package com.boutiqueshop.servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

public class AdminDashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/boutique_shop", "root", "")) {

            Statement stmt = conn.createStatement();
            ResultSet rs;

            // Total Users
            rs = stmt.executeQuery("SELECT COUNT(*) FROM users");
            rs.next();
            request.setAttribute("totalUsers", rs.getInt(1));

            // Total Products
            rs = stmt.executeQuery("SELECT COUNT(*) FROM products");
            rs.next();
            request.setAttribute("totalProducts", rs.getInt(1));

            // Total Orders
            rs = stmt.executeQuery("SELECT COUNT(*) FROM orders");
            rs.next();
            request.setAttribute("totalOrders", rs.getInt(1));

            // Total Sales
            rs = stmt.executeQuery("SELECT SUM(total_amount) FROM orders");
            rs.next();
            request.setAttribute("totalSales", rs.getDouble(1));

            // Forward to JSP
            RequestDispatcher rd = request.getRequestDispatcher("adminDashboard.jsp");
            rd.forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException("Database error", e);
        }
    }
}
