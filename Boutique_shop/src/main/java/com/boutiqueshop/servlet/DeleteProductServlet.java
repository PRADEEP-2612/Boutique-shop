package com.boutiqueshop.servlet;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.boutiqueshop.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class DeleteProductServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        String idStr = req.getParameter("id");

        if (idStr == null || idStr.isEmpty()) {
            session.setAttribute("error", "Invalid product ID.");
            resp.sendRedirect(req.getContextPath() + "/products.jsp");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            String imagePath = null;
            String selectSQL = "SELECT image_path FROM products WHERE id=?";
            try (PreparedStatement ps = con.prepareStatement(selectSQL)) {
                ps.setInt(1, Integer.parseInt(idStr));
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) imagePath = rs.getString("image_path");
                }
            }

            String deleteSQL = "DELETE FROM products WHERE id=?";
            try (PreparedStatement psDelete = con.prepareStatement(deleteSQL)) {
                psDelete.setInt(1, Integer.parseInt(idStr));
                int deleted = psDelete.executeUpdate();
                if (deleted > 0 && imagePath != null) {
                    File imgFile = new File(imagePath);
                    if (imgFile.exists()) imgFile.delete();
                    session.setAttribute("message", "Product deleted successfully!");
                } else if (deleted > 0) {
                    session.setAttribute("message", "Product deleted successfully!");
                } else {
                    session.setAttribute("error", "Failed to delete product.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("error", "Database error: " + e.getMessage());
        }

        resp.sendRedirect(req.getContextPath() + "/products.jsp");
    }
}
