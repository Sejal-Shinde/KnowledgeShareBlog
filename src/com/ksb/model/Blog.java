package com.ksb.model;

import java.sql.Timestamp;

public class Blog {
    private int id;
    private int userId;
    private String title;
    private String content;
    private Timestamp createdAt;

    public Blog() {}
    public Blog(int id, int userId, String title, String content, Timestamp createdAt) {
        this.id = id; this.userId = userId; this.title = title; this.content = content; this.createdAt = createdAt;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public java.sql.Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(java.sql.Timestamp createdAt) { this.createdAt = createdAt; }
}
