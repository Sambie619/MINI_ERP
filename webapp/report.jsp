<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ page import="java.util.*, com.telious.dao.*, com.telious.beans.*" %>

<%
    ArrayList<Sales> list = SalesDAO.getAllOrderDetails();
    float grandTotal = 0;
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Reports</title>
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

<table border="1">
<tr>
    <th>ID</th>
    <th>Customer</th>
    <th>Item</th>
    <th>Price</th>
    <th>Qty</th>
    <th>Date</th>
    <th>Total</th>
</tr>

<% for(Sales s : list){ 
    grandTotal += s.getTotal();
%>
<tr>
    <td><%=s.getSalesId()%></td>
    <td><%=s.getCustName()%></td>
    <td><%=s.getItemName()%></td>
    <td><%=s.getItemPrice()%></td>
    <td><%=s.getQuantity()%></td>
    <td><%=s.getSalesDate()%></td>
    <td><%=s.getTotal()%></td>
</tr>
<% } %>

<tr>
    <td colspan="6"><b>Grand Total</b></td>
    <td><b><%=grandTotal%></b></td>
</tr>

</table>
</body>
</html>