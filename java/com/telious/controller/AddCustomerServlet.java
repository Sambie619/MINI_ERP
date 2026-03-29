package com.telious.controller;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.telious.beans.Customer;
import com.telious.dao.CustomerDAO;

@WebServlet("/AddCustomerServlet")
public class AddCustomerServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String address = req.getParameter("address");

        Customer c = new Customer();
        c.setCustName(name);
        c.setCustAddress(address);

        CustomerDAO.insertCustomer(c);

        // redirect back or to sales page
        res.sendRedirect("addCustomer.jsp");
    }
}
