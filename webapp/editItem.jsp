<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ page import="java.util.*, com.telious.dao.*, com.telious.beans.*" %>

<%
    int id = Integer.parseInt(request.getParameter("id"));
    Item temp = new Item();
    temp.setItemId(id);

    ArrayList<Item> list = ItemDAO.getItemDetails(temp);
    Item i = list.get(0);
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edit Item</title>
</head>
<body>
<div>
    <a href="index.jsp">Home</a> |
    <a href="addCustomer.jsp">Customer</a> |
    <a href="addItem.jsp">Item</a> |
    <a href="sales.jsp">Sales</a> |
    <a href="report.jsp">Report</a>
</div>
<hr>
<form action="UpdateItemServlet" method="post">
    <input type="hidden" name="id" value="<%=i.getItemId()%>">

    Name: <input type="text" name="name" value="<%=i.getItemName()%>"><br>
    Price: <input type="number" step="0.01" name="price" value="<%=i.getItemPrice()%>"><br>

    <button type="submit">Update</button>
</form>
</body>
</html>