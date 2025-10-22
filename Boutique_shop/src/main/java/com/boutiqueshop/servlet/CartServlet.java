package com.boutiqueshop.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.boutiqueshop.model.CartItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        // Safely get cart from session
        List<CartItem> cart = new ArrayList<>();
        Object cartObj = session.getAttribute("cart");
        if (cartObj instanceof List<?>) {
            for (Object o : (List<?>) cartObj) {
                if (o instanceof CartItem) {
                    cart.add((CartItem) o);
                }
            }
        }
        session.setAttribute("cart", cart);

        // Forward to JSP to display cart
        req.getRequestDispatcher("cart.jsp").forward(req, resp);
    }
}
