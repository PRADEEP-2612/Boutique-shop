package com.boutiqueshop.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.boutiqueshop.model.Product;
import com.boutiqueshop.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ProductListServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Product> products = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM products";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        int id = rs.getInt("id");
                        String name = rs.getString("name");
                        double price = rs.getDouble("price");
                        String imagePath = rs.getString("image_path");
                        int categoryId = rs.getInt("category_id");
                        String categoryName;
                        switch (categoryId) {
                            case 1: categoryName = "Men Formal"; break;
                            case 2: categoryName = "Men Casual"; break;
                            case 3: categoryName = "Women Formal"; break;
                            case 4: categoryName = "Women Casual"; break;
                            default: categoryName = "Uncategorized"; break;
                        }

                        products.add(new Product(id, name, price, imagePath, categoryId, categoryName));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        req.setAttribute("products", products);
        req.getRequestDispatcher("products.jsp").forward(req, resp);
    }
}
