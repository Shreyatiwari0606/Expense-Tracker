package com.expensetracker.servlet;

import com.expensetracker.DBConnection;
import com.expensetracker.servlet.Expense;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/EditExpenseServlet")
public class EditExpenseServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // STEP 1: Show the form pre-filled with expense data (GET request)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int expenseId = Integer.parseInt(request.getParameter("id"));
        int userId = Integer.parseInt(request.getParameter("userId"));

        String sql = "SELECT id, user_id, title, amount, category, date FROM expenses WHERE id = ? AND user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, expenseId);
            ps.setInt(2, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Expense expense = new Expense(
                            rs.getInt("id"),
                            rs.getInt("user_id"),
                            rs.getString("title"),
                            rs.getDouble("amount"),
                            rs.getString("category"),
                            rs.getDate("date")
                    );
                    // attach to request so JSP can access it
                    request.setAttribute("expense", expense);
                    request.getRequestDispatcher("EditExpense.jsp").forward(request, response);
                } else {
                    response.sendRedirect("viewExpenses.jsp?error=Expense+not+found");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("viewExpenses.jsp?error=Unable+to+load+expense");
        }
    }

    // STEP 2: Update the expense with new values (POST request)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        int userId = Integer.parseInt(request.getParameter("userId"));
        String title = request.getParameter("title");
        double amount = Double.parseDouble(request.getParameter("amount"));
        String category = request.getParameter("category");
        java.sql.Date sqlDate = java.sql.Date.valueOf(request.getParameter("date"));

        String sql = "UPDATE expenses SET title=?, amount=?, category=?, date=? WHERE id=? AND user_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setDouble(2, amount);
            ps.setString(3, category);
            ps.setDate(4, sqlDate);
            ps.setInt(5, id);
            ps.setInt(6, userId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                response.sendRedirect("viewExpenses");
            } else {
                response.sendRedirect("viewExpenses?error=Unable+to+update");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("viewExpenses?error=Error+updating+expense");
        }
    }
}
