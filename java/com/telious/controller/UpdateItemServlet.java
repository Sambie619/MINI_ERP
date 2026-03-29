package com.telious.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.telious.beans.Item;
import com.telious.dao.ItemDAO;

@WebServlet("/UpdateItemServlet")
public class UpdateItemServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        float price = Float.parseFloat(req.getParameter("price"));

        Item i = new Item();
        i.setItemId(id);
        i.setItemName(name);
        i.setItemPrice(price);

        ItemDAO.updateItem(i);

        res.sendRedirect("addItem.jsp");
    }
}
