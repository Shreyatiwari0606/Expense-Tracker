package com.expensetracker.servlet;

import com.expensetracker.DBConnection;
import com.expensetracker.servlet.Expense;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/viewExpenses")
public class ViewExpensesServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // 🔹 Get userId from session (NOT hardcoded)
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login.jsp"); // if not logged in
            return;
        }
        int userId = (int) session.getAttribute("userId");

        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT id, user_id, title, amount, category, date FROM expenses WHERE user_id = ? ORDER BY date DESC, id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                double totalAmount = 0.0;

                while (rs.next()) {
                    Expense e = new Expense(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getString("title"),
                        rs.getDouble("amount"),
                        rs.getString("category"),
                        rs.getDate("date")
                    );
                    expenses.add(e);
                    totalAmount += e.getAmount();
                }
                                      
                                         
                                            
                request.setAttribute("expenses", expenses);
                request.setAttribute("viewUserId", userId);
                request.setAttribute("totalAmount", totalAmount);
            }

            request.getRequestDispatcher("viewExpenses.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Unable to load expenses: " + e.getMessage());
            request.getRequestDispatcher("viewExpenses.jsp").forward(request, response);
        }
    }
}
