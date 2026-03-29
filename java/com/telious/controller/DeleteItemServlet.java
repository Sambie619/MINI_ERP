package com.telious.controller;

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.telious.beans.Item;
import com.telious.dao.ItemDAO;

@WebServlet("/DeleteItemServlet")
public class DeleteItemServlet extends HttpServlet {

  
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        Item i = new Item();
        i.setItemId(id);

        ItemDAO.deleteItem(i);

        res.sendRedirect("addItem.jsp");
    }
}
