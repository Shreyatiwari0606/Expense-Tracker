package com.expensetracker.servlet;

import java.sql.Date;

public class Expense {
    private int id;
    private int userId;
    private String title;
    private double amount;
    private String category;
    private Date date;

    public Expense(int id, int userId, String title, double amount, String category, Date date) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    // getters
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getTitle() { return title; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }
    public Date getDate() { return date; }

    // setters (optional if needed)
    public void setId(int id) { this.id = id; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setTitle(String title) { this.title = title; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setCategory(String category) { this.category = category; }
    public void setDate(Date date) { this.date = date; }
}
