package com.boutiqueshop.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class ContactServlet extends HttpServlet {
	private static final long serialVersionUID = 1L; 
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Match exactly the input names from contact.jsp
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String phno = req.getParameter("phno"); // check that your form input name is "phno"
        String message = req.getParameter("message");

        // Optionally, you can save these to the database later

        // Set a success message in session
        req.getSession().setAttribute("contactSuccess",
                "Thank you, " + name + "! Your message has been received successfully.");

        // Redirect back to contact.jsp to show success message
        resp.sendRedirect("contact.jsp");
    }
}
