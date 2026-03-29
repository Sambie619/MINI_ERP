<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ page import="java.util.*, com.telious.dao.*, com.telious.beans.*" %>

<%
    int id = Integer.parseInt(request.getParameter("id"));
    Customer temp = new Customer();
    temp.setCustId(id);

    ArrayList<Customer> list = CustomerDAO.getCustomerDetails(temp);
    Customer c = list.get(0);
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edit Customer</title>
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
<form action="UpdateCustomerServlet" method="post">
    <input type="hidden" name="id" value="<%=c.getCustId()%>">

    Name: <input type="text" name="name" value="<%=c.getCustName()%>"><br>
    Address: <input type="text" name="address" value="<%=c.getCustAddress()%>"><br>

    <button type="submit">Update</button>
</form>
</body>
</html>