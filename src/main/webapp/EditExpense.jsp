<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.expensetracker.servlet.Expense" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Expense</title>
    <style>
        form { width: 400px; margin: 20px auto; padding: 20px; border: 1px solid #ddd; border-radius: 5px; }
        label { display: block; margin: 8px 0 4px; }
        input, select { width: 100%; padding: 8px; margin-bottom: 10px; }
        button { padding: 10px 20px; background: #007bff; color: #fff; border: none; border-radius: 4px; cursor: pointer; }
        button:hover { background: #0056b3; }
    </style>
</head>
<body>
    <h2 style="text-align:center;">Edit Expense</h2>

    <%
        Expense expense = (Expense) request.getAttribute("expense");
        if (expense == null) {
    %>
        <p style="color:red; text-align:center;">Expense not found.</p>
    <% } else { %>
        <form action="EditExpenseServlet" method="post">
            <!-- hidden fields to keep track of which expense -->
            <input type="hidden" name="id" value="<%= expense.getId() %>">
            <input type="hidden" name="userId" value="<%= expense.getUserId() %>">

            <label for="title">Title</label>
            <input type="text" id="title" name="title" value="<%= expense.getTitle() %>" required>

            <label for="amount">Amount</label>
            <input type="number" step="0.01" id="amount" name="amount" value="<%= expense.getAmount() %>" required>

            <label for="category">Category</label>
            <input type="text" id="category" name="category" value="<%= expense.getCategory() %>" required>

            <label for="date">Date</label>
            <input type="date" id="date" name="date" value="<%= expense.getDate() %>" required>

            <button type="submit">Update Expense</button>
        </form>
    <% } %>
</body>
</html>
