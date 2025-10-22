package com.boutiqueshop.servlet;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.boutiqueshop.util.DBConnection;
import com.boutiqueshop.util.PathUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@MultipartConfig
public class AddProductServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String UPLOAD_FOLDER = "C:/BoutiqueShopUploads/";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession();

        String name = req.getParameter("name");
        String priceStr = req.getParameter("price");
        String categoryIdStr = req.getParameter("categoryId");
        Part filePart = req.getPart("imageFile");

        if (name == null || priceStr == null || categoryIdStr == null || filePart == null || filePart.getSize() == 0) {
            session.setAttribute("error", "All fields are required.");
            resp.sendRedirect(req.getContextPath() + "/products.jsp");
            return;
        }

        String fileName = PathUtil.getFileName(filePart); // only filename
        File uploadDir = new File(UPLOAD_FOLDER);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        filePart.write(UPLOAD_FOLDER + fileName);

        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO products(name, price, category_id, image_path) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, name);
                ps.setDouble(2, Double.parseDouble(priceStr));
                ps.setInt(3, Integer.parseInt(categoryIdStr));
                ps.setString(4, fileName); // only filename in DB
                ps.executeUpdate();
            }
            session.setAttribute("message", "Product added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("error", "Database error: " + e.getMessage());
        }

        resp.sendRedirect(req.getContextPath() + "/products.jsp");
    }
}
