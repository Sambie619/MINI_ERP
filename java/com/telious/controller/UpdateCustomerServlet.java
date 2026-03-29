package com.telious.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.telious.beans.Customer;
import com.telious.dao.CustomerDAO;

@WebServlet("/UpdateCustomerServlet")
public class UpdateCustomerServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        String address = req.getParameter("address");

        Customer c = new Customer();
        c.setCustId(id);
        c.setCustName(name);
        c.setCustAddress(address);

        CustomerDAO.updateCustomer(c);

        res.sendRedirect("addCustomer.jsp");
    }
}
