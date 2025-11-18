package com.swayam.smartlib.dao;

import com.swayam.smartlib.model.Book;
import com.swayam.smartlib.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BooksDAO {

    // Fetch all books
    public static List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();

        String sql = "SELECT * FROM books";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("category"),
                        rs.getBoolean("available")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Insert a book
    public static boolean addBook(Book b) {
        String sql = "INSERT INTO books(title, author, category, available) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, b.getTitle());
            stmt.setString(2, b.getAuthor());
            stmt.setString(3, b.getCategory());
            stmt.setBoolean(4, b.isAvailable());

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Update a book
    public static boolean updateBook(Book b) {
        String sql = "UPDATE books SET title=?, author=?, category=?, available=? WHERE id=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, b.getTitle());
            stmt.setString(2, b.getAuthor());
            stmt.setString(3, b.getCategory());
            stmt.setBoolean(4, b.isAvailable());
            stmt.setInt(5, b.getId());

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete a book
    public static boolean deleteBook(int id) {
        String sql = "DELETE FROM books WHERE id=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
