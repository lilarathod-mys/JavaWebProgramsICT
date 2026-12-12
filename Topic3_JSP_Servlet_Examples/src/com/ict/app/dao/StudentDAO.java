package com.ict.app.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.ict.app.model.Student;
import com.ict.app.util.DBUtil;

public class StudentDAO {

    private void logSql(String action, String sql, Object... params) {
        System.out.println("[SQL][" + action + "] " + sql);
        if (params != null && params.length > 0) {
            System.out.println("[SQL][" + action + "] params=" + Arrays.toString(params));
        }
    }

    public void createTableIfNotExists() {
        String sql = "CREATE TABLE IF NOT EXISTS students ("
                + "id INT PRIMARY KEY AUTO_INCREMENT,"
                + "name VARCHAR(100) NOT NULL,"
                + "email VARCHAR(100) NOT NULL,"
                + "course VARCHAR(100) NOT NULL"
                + ")";
        logSql("createTableIfNotExists", sql);
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement()) {
            st.execute(sql);
            System.out.println("[SQL][createTableIfNotExists] executed");
        } catch (SQLException e) {
            System.out.println("[SQL][createTableIfNotExists] ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public int insert(Student s) {
        String sql = "INSERT INTO students(name, email, course) VALUES (?, ?, ?)";
        logSql("insert", sql, s.getName(), s.getEmail(), s.getCourse());
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());
            int rows = ps.executeUpdate();
            System.out.println("[SQL][insert] rows=" + rows);
            return rows;
        } catch (SQLException e) {
            System.out.println("[SQL][insert] ERROR: " + e.getMessage());
            e.printStackTrace();
            return 0;
        }
    }

    public int update(Student s) {
        String sql = "UPDATE students SET name=?, email=?, course=? WHERE id=?";
        logSql("update", sql, s.getName(), s.getEmail(), s.getCourse(), s.getId());
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());
            ps.setInt(4, s.getId());
            int rows = ps.executeUpdate();
            System.out.println("[SQL][update] rows=" + rows);
            return rows;
        } catch (SQLException e) {
            System.out.println("[SQL][update] ERROR: " + e.getMessage());
            e.printStackTrace();
            return 0;
        }
    }

    public int delete(int id) {
        String sql = "DELETE FROM students WHERE id=?";
        logSql("delete", sql, id);
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println("[SQL][delete] rows=" + rows);
            return rows;
        } catch (SQLException e) {
            System.out.println("[SQL][delete] ERROR: " + e.getMessage());
            e.printStackTrace();
            return 0;
        }
    }

    public Student findById(int id) {
        String sql = "SELECT * FROM students WHERE id=?";
        logSql("findById", sql, id);
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Student s = map(rs);
                    System.out.println("[SQL][findById] found id=" + s.getId());
                    return s;
                }
            }
            System.out.println("[SQL][findById] not found id=" + id);
        } catch (SQLException e) {
            System.out.println("[SQL][findById] ERROR: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public List<Student> findAll() {
        List<Student> list = new ArrayList<Student>();
        String sql = "SELECT * FROM students ORDER BY id DESC";
        logSql("findAll", sql);
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
            System.out.println("[SQL][findAll] rows=" + list.size());
        } catch (SQLException e) {
            System.out.println("[SQL][findAll] ERROR: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    private Student map(ResultSet rs) throws SQLException {
        return new Student(rs.getInt("id"), rs.getString("name"),
                rs.getString("email"), rs.getString("course"));
    }
}
