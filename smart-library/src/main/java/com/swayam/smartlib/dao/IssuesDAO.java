package com.swayam.smartlib.dao;

import com.swayam.smartlib.model.IssueRecord;
import com.swayam.smartlib.util.DBUtil;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class IssuesDAO {

    public static List<IssueRecord> getAllIssues() {
        List<IssueRecord> list = new ArrayList<>();

        String sql = """
            SELECT issues.id, books.title AS book, students.name AS student,
                   issues.issue_date, issues.return_date
            FROM issues
            JOIN books ON issues.book_id = books.id
            JOIN students ON issues.student_id = students.id
        """;

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new IssueRecord(
                        rs.getInt("id"),
                        rs.getString("book"),
                        rs.getString("student"),
                        rs.getDate("issue_date").toLocalDate(),
                        rs.getDate("return_date") == null ? null : rs.getDate("return_date").toLocalDate()
                ));
            }

        } catch (Exception e) { e.printStackTrace(); }

        return list;
    }

    public static boolean issueBook(int bookId, int studentId) {
        String sql = "INSERT INTO issues (book_id, student_id, issue_date) VALUES (?, ?, CURDATE())";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bookId);
            ps.setInt(2, studentId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); return false; }
    }

    public static boolean returnBook(int issueId) {
        String sql = "UPDATE issues SET return_date = CURDATE() WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, issueId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); return false; }
    }
}
