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
public class EditProductServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String UPLOAD_FOLDER = "C:/BoutiqueShopUploads/";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession();

        String idStr = req.getParameter("id");
        String name = req.getParameter("name");
        String priceStr = req.getParameter("price");
        String categoryIdStr = req.getParameter("categoryId");
        Part filePart = req.getPart("imageFile");

        if (idStr == null || name == null || priceStr == null || categoryIdStr == null) {
            session.setAttribute("error", "Invalid input.");
            resp.sendRedirect(req.getContextPath() + "/products.jsp");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            String imagePath = null;
            if (filePart != null && filePart.getSize() > 0) {
                String fileName = PathUtil.getFileName(filePart);
                File uploadDir = new File(UPLOAD_FOLDER);
                if (!uploadDir.exists()) uploadDir.mkdirs();
                filePart.write(UPLOAD_FOLDER + fileName);
                imagePath = fileName;
            }

            String sql;
            if (imagePath != null) {
                sql = "UPDATE products SET name=?, price=?, category_id=?, image_path=? WHERE id=?";
            } else {
                sql = "UPDATE products SET name=?, price=?, category_id=? WHERE id=?";
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, name);
                ps.setDouble(2, Double.parseDouble(priceStr));
                ps.setInt(3, Integer.parseInt(categoryIdStr));
                if (imagePath != null) {
                    ps.setString(4, imagePath);
                    ps.setInt(5, Integer.parseInt(idStr));
                } else {
                    ps.setInt(4, Integer.parseInt(idStr));
                }
                ps.executeUpdate();
            }

            session.setAttribute("message", "Product updated successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("error", "Database error: " + e.getMessage());
        }

        resp.sendRedirect(req.getContextPath() + "/products.jsp");
    }
}
