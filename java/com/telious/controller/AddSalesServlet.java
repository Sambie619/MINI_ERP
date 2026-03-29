package com.telious.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.telious.beans.Sales;
import com.telious.dao.SalesDAO;

@WebServlet("/AddSalesServlet")
public class AddSalesServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int custId = Integer.parseInt(req.getParameter("custId"));
        int itemId = Integer.parseInt(req.getParameter("itemId"));
        int qty = Integer.parseInt(req.getParameter("qty"));
        String date = req.getParameter("date");

        Sales s = new Sales();
        s.setCustId(custId);
        s.setItemId(itemId);
        s.setQuantity(qty);
        s.setSalesDate(date);

        //  get price from DB
        float price = SalesDAO.getPrice(s);

        //  calculate total
        float total = price * qty;
        s.setTotal(total);

        //  insert
        SalesDAO.insertOrder(s);

        res.sendRedirect("sales.jsp");
    }
}
