package com.expensetracker.servlet;

import com.expensetracker.DBConnection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/DeleteExpenseServlet")
public class DeleteExpenseServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        // 1. Get expense ID from request and parse to int
        String idParam = request.getParameter("id");
        int id = 0;
        if (idParam != null) {
            try {
                id = Integer.parseInt(idParam);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        // 2. Get user ID from request and parse to int
        String userIdParam = request.getParameter("userId");
        int userId = 0;
        if (userIdParam != null) {
            try {
                userId = Integer.parseInt(userIdParam);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }

        // 3. Delete expense from DB safely (check both id and user_id)
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "DELETE FROM expenses WHERE id = ? AND user_id = ?")) {

            ps.setInt(1, id);       // expense id
            ps.setInt(2, userId);   // user id
            ps.executeUpdate();

            // 4. Redirect back to the same user's expense list
            response.sendRedirect("viewExpenses?userId=" + userId);

        } catch (Exception e) {
            e.printStackTrace();
            // Redirect to default page with error message if deletion fails
            response.sendRedirect("viewExpenses?userId=1&error=Delete failed");
        }
    }

    
}
