package com.telious.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.telious.beans.Item;
import com.telious.dao.ItemDAO;

@WebServlet("/AddItemServlet")
public class AddItemServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        float price = Float.parseFloat(req.getParameter("price"));

        Item i = new Item();
        i.setItemName(name);
        i.setItemPrice(price);

        ItemDAO.insertItem(i);

        res.sendRedirect("addItem.jsp");
    }
}
