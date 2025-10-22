package com.boutiqueshop.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.boutiqueshop.model.Product;
import com.boutiqueshop.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ViewProductsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ArrayList<Product> products = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM products";
            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    double price = rs.getDouble("price");
                    int categoryId = rs.getInt("category_id");
                    String imagePath = rs.getString("image_path");

                    String categoryName = switch (categoryId) {
                        case 1 -> "Men Formal";
                        case 2 -> "Men Casual";
                        case 3 -> "Women Formal";
                        case 4 -> "Women Casual";
                        default -> "Uncategorized";
                    };

                    products.add(new Product(id, name, price, imagePath, categoryId, categoryName));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        req.setAttribute("products", products);
        req.getRequestDispatcher("products.jsp").forward(req, resp);
    }
}
