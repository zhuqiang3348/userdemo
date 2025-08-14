package com.demo.dao;

import com.demo.model.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
    private String jdbcURL = "jdbc:mysql://localhost:3306/your_database?useSSL=false&characterEncoding=utf8";
    private String jdbcUsername = "root";
    private String jdbcPassword = "password";

    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (ClassNotFoundException e) {
            throw new SQLException(e);
        }
    }

    public List<User> findAll() throws SQLException {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM user";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                User u = new User();
                u.setUser_id(rs.getInt("user_id"));
                u.setUser_name(rs.getString("user_name"));
                u.setUser_pwd(rs.getString("user_pwd"));
                u.setUser_phone(rs.getString("user_phone"));
                u.setUser_age(rs.getString("user_age"));
                u.setUser_sex(rs.getString("user_sex"));
                list.add(u);
            }
        }
        return list;
    }

    public User findById(int id) throws SQLException {
        String sql = "SELECT * FROM user WHERE user_id=?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                User u = new User();
                u.setUser_id(rs.getInt("user_id"));
                u.setUser_name(rs.getString("user_name"));
                u.setUser_pwd(rs.getString("user_pwd"));
                u.setUser_phone(rs.getString("user_phone"));
                u.setUser_age(rs.getString("user_age"));
                u.setUser_sex(rs.getString("user_sex"));
                return u;
            }
        }
        return null;
    }

    public void add(User user) throws SQLException {
        String sql = "INSERT INTO user(user_name,user_pwd,user_phone,user_age,user_sex) VALUES (?,?,?,?,?)";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, user.getUser_name());
            stmt.setString(2, user.getUser_pwd());
            stmt.setString(3, user.getUser_phone());
            stmt.setString(4, user.getUser_age());
            stmt.setString(5, user.getUser_sex());
            stmt.executeUpdate();
        }
    }

    public void update(User user) throws SQLException {
        String sql = "UPDATE user SET user_name=?,user_pwd=?,user_phone=?,user_age=?,user_sex=? WHERE user_id=?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, user.getUser_name());
            stmt.setString(2, user.getUser_pwd());
            stmt.setString(3, user.getUser_phone());
            stmt.setString(4, user.getUser_age());
            stmt.setString(5, user.getUser_sex());
            stmt.setInt(6, user.getUser_id());
            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM user WHERE user_id=?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
