package com.library;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    // Insert a new book
    public void addBook(String title, String author) {
        String sql = "INSERT INTO books (title, author, available) VALUES (?, ?, true)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.executeUpdate();
            System.out.println("Book added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View all books
    public List<String> getAllBooks() {
        List<String> books = new ArrayList<>();
        String sql = "SELECT * FROM books";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                books.add(rs.getInt("id") + " | " +
                          rs.getString("title") + " | " +
                          rs.getString("author") + " | " +
                          (rs.getBoolean("available") ? "Available" : "Issued"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }
 // Issue a book (set available = false)
    public void issueBook(int bookId) {
        String sql = "UPDATE books SET available = false WHERE id = ? AND available = true";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, bookId);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Book issued successfully!");
            } else {
                System.out.println("Book not available or invalid ID.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Return a book (set available = true)
    public void returnBook(int bookId) {
        String sql = "UPDATE books SET available = true WHERE id = ? AND available = false";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, bookId);
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Book returned successfully!");
            } else {
                System.out.println("Book not issued or invalid ID.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
