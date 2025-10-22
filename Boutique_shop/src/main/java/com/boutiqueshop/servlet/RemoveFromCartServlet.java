package com.boutiqueshop.servlet;

import java.io.IOException;
import java.util.List;

import com.boutiqueshop.model.CartItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class RemoveFromCartServlet extends HttpServlet {
	private static final long serialVersionUID = 1L; 
    @SuppressWarnings("unchecked")
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String productIdStr = req.getParameter("productId");
        if (productIdStr == null) {
            resp.sendRedirect("cart");
            return;
        }

        int productId;
        try {
            productId = Integer.parseInt(productIdStr);
        } catch (NumberFormatException e) {
            resp.sendRedirect("cart");
            return;
        }

        HttpSession session = req.getSession();
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (cart != null) {
            cart.removeIf(item -> item.getProductId() == productId);
        }

        // Redirect back to the cart page
        resp.sendRedirect("cart");
    }
}
