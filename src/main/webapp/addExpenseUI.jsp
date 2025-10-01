<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Expense</title>
    <link rel="stylesheet" href="addExpenseUI.css">
</head>
<body>
    <h2>Add New Expense</h2>
    <form action="AddExpenseServlet" method="post">
        <label>Description:</label>
        <input type="text" name="title" required><br><br>

        <label>Amount:</label>
        <input type="number" step="0.01" name="amount" required><br><br>


        <label>Category:</label>
        <input type="text" name="category" required><br><br>

        <label>Date:</label>
        <input type="date" name="date" required><br><br>

        <button type="submit">Add Expense</button>
        <p><a href="viewExpenses">View my expenses</a></p>
        
    </form>
</body>
</html>
