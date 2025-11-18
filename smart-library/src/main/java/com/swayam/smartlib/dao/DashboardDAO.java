package com.swayam.smartlib.dao;

import com.swayam.smartlib.util.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardDAO {

    private static int count(String sql) {
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getInt(1);

        } catch (Exception e) { e.printStackTrace(); }

        return 0;
    }

    public static int getTotalBooks() {
        return count("SELECT COUNT(*) FROM books");
    }

    public static int getIssuedBooks() {
        return count("SELECT COUNT(*) FROM issues WHERE return_date IS NULL");
    }

    public static int getAvailableBooks() {
        return count("SELECT COUNT(*) FROM books WHERE available = TRUE");
    }

    public static int getTotalStudents() {
        return count("SELECT COUNT(*) FROM students");
    }
}
