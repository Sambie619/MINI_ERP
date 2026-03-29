<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.*, com.telious.dao.*, com.telious.beans.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Add Item</title>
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
<form action="AddItemServlet" method="post">
    Name: <input type="text" name="name" required><br>
    Price: <input type="number" step="0.01" name="price" required><br>
    <button type="submit">Save</button>
</form>

<hr>

<%
    ArrayList<Item> list = ItemDAO.listItems();
%>

<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Price</th>
    <th>Action</th>
</tr>

<% for(Item i : list){ %>
<tr>
    <td><%=i.getItemId()%></td>
    <td><%=i.getItemName()%></td>
    <td><%=i.getItemPrice()%></td>
    <td>
        <a href="editItem.jsp?id=<%=i.getItemId()%>">Edit</a>
        |
        <a href="DeleteItemServlet?id=<%=i.getItemId()%>">Delete</a>
    </td>
</tr>
<% } %>

</table>
</body>
</html>