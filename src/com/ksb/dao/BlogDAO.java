package com.ksb.dao;

import com.ksb.model.Blog;
import com.ksb.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BlogDAO {
    public boolean create(Blog blog) throws SQLException {
        String sql = "INSERT INTO blogs (user_id, title, content) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, blog.getUserId());
            ps.setString(2, blog.getTitle());
            ps.setString(3, blog.getContent());
            return ps.executeUpdate() == 1;
        }
    }

    public List<Blog> findAll() throws SQLException {
        String sql = "SELECT b.id, b.user_id, b.title, b.content, b.created_at, u.username FROM blogs b JOIN users u ON b.user_id = u.id ORDER BY b.created_at DESC";
        List<Blog> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Blog b = new Blog(rs.getInt("id"), rs.getInt("user_id"),
                                  rs.getString("title"), rs.getString("content"),
                                  rs.getTimestamp("created_at"));
                list.add(b);
            }
        }
        return list;
    }

    public Blog findById(int id) throws SQLException {
        String sql = "SELECT id, user_id, title, content, created_at FROM blogs WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Blog(rs.getInt("id"), rs.getInt("user_id"),
                                    rs.getString("title"), rs.getString("content"),
                                    rs.getTimestamp("created_at"));
                }
            }
        }
        return null;
    }

    public boolean update(Blog blog) throws SQLException {
        String sql = "UPDATE blogs SET title = ?, content = ? WHERE id = ? AND user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, blog.getTitle());
            ps.setString(2, blog.getContent());
            ps.setInt(3, blog.getId());
            ps.setInt(4, blog.getUserId());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean delete(int id, int userId) throws SQLException {
        String sql = "DELETE FROM blogs WHERE id = ? AND user_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setInt(2, userId);
            return ps.executeUpdate() == 1;
        }
    }
}
