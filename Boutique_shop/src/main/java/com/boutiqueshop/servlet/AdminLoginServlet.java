package com.boutiqueshop.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class AdminLoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L; 
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if ("admin".equals(username) && "admin123".equals(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("adminName", username);
            session.setAttribute("userRole", "admin");
            response.sendRedirect("adminDashboard.jsp");
        } else {
            HttpSession session = request.getSession();
            session.setAttribute("adminError", "Invalid username or password");
            response.sendRedirect("adminLogin.jsp");
        }
    }
}
