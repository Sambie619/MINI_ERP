<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.*, com.telious.dao.*, com.telious.beans.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Add Customer</title>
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
<form action="AddCustomerServlet" method="post">
    Name: <input type="text" name="name" required><br>
    Address: <input type="text" name="address" required><br>
    <button type="submit">Save</button>
</form>

<hr>

<%
    ArrayList<Customer> list = CustomerDAO.listCustomer();
%>

<table border="1">
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Address</th>
    <th>Action</th>
</tr>

<% for(Customer c : list){ %>
<tr>
    <td><%=c.getCustId()%></td>
    <td><%=c.getCustName()%></td>
    <td><%=c.getCustAddress()%></td>
    <td>
        <a href="editCustomer.jsp?id=<%=c.getCustId()%>">Edit</a>
        |
        <a href="DeleteCustomerServlet?id=<%=c.getCustId()%>">Delete</a>
    </td>
</tr>
<% } %>
</table>
</body>
</html>