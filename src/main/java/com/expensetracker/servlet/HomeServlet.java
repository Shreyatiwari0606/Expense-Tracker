package com.expensetracker.servlet;
import com.expensetracker.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.*;
import javax.servlet.http.*;

public class HomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // 1️⃣ Check if user is already logged in
        if (session != null && session.getAttribute("userId") != null) {
            response.sendRedirect("addExpenseUI.jsp"); // user already logged in
            return;
        }

        // 2️⃣ Check if any user exists in DB (to distinguish new vs returning)
        boolean isNewUser = true; // assume new user by default
        try (Connection con = DBConnection.getConnection()) {
            if (con != null) {
                String sql = "SELECT COUNT(*) FROM users"; // your table name
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    int count = rs.getInt(1);
                    if (count > 0) {
                        isNewUser = false; // at least one user exists → returning user
                    }
                }
                rs.close();
                ps.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // 3️⃣ Redirect based on user type
        if (isNewUser) {
            response.sendRedirect("register.jsp"); // new user
        } else {
            response.sendRedirect("login.jsp"); // returning user
        }
    }
}

