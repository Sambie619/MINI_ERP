<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ page import="java.util.*, com.telious.dao.*, com.telious.beans.*" %>

<%
    ArrayList<Sales> customers = SalesDAO.retrieveCustomer();
    ArrayList<Sales> items = SalesDAO.retrieveItem();
%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Sales</title>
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

<form action="AddSalesServlet" method="post">

    Customer:
    <select name="custId">
        <% for(Sales c : customers){ %>
            <option value="<%=c.getCustId()%>">
                <%=c.getCustName()%>
            </option>
        <% } %>
    </select>
    <br>

    Item:
    <select name="itemId">
        <% for(Sales i : items){ %>
            <option value="<%=i.getItemId()%>">
                <%=i.getItemName()%>
            </option>
        <% } %>
    </select>
    <br>

    Quantity:
    <input type="number" name="qty" required><br>

    Date:
    <input type="date" name="date"><br>

    <button type="submit">Save</button>
</form>
</body>
</html>