<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.expensetracker.servlet.Expense" %>
<!DOCTYPE html>
<html>
<head>
    <title>View Expenses</title>
    <link rel="stylesheet" href="viewExpenses.css">
    
</head>
<body>
    <h2>Expenses for user id: <%= request.getAttribute("viewUserId") %></h2>

    <% if (request.getAttribute("error") != null) { %>
        <div style="color:red;"><%= request.getAttribute("error") %></div>
    <% } %>

    <a href="addExpenseUI.jsp">+ Add new expense</a> &nbsp;|&nbsp;
 <%-- <a href="ViewExpensesServlet?userId=1">View user 1</a>  --%>  

    <br/><br/>
    <%
        List<Expense> list = (List<Expense>) request.getAttribute("expenses");
        if (list == null || list.isEmpty()) {
    %>
        <p><em>No expenses found.</em></p>
    <% } else { %>
        <table>
            <tr>
                <th>#</th>
                <th>Title</th>
                <th>Amount</th>
                <th>Category</th>
                <th>Date</th>
                <th>Update</th>
            </tr>
            <%
                int i = 1;
                for (Expense e : list) {
            %>
            <tr>
                <td><%= i++ %></td>
                <td><%= e.getTitle() %></td>
                <td>₹ <%= String.format("%.2f", e.getAmount()) %></td>
                <td><%= e.getCategory() %></td>
                <td class="small"><%= e.getDate() %></td>
                <td>
                 <a href="EditExpenseServlet?id=<%= e.getId() %>&userId=<%= e.getUserId() %>">✏️Edit</a> 
                   <a href="DeleteExpenseServlet?id=<%= e.getId() %>&userId=<%= e.getUserId() %>" 
   onclick="return confirm('Are you sure you want to delete this expense?');">
   🗑️Delete
</a>
                   
                </td>
            </tr>
            <% } %>
        </table>
        <%
    Double total = (Double) request.getAttribute("totalAmount");
    if (total != null) {
%>
    <h3>Total Expense: ₹ <%= String.format("%.2f", total) %></h3>
<%
    }
%>
        
    <% } %>
</body>
</html>