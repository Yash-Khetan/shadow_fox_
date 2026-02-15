package DAO;

import dbConnection.DBConnect;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class IssueDAO {
    public void createIssue(int userId, int bookId) throws SQLException {

        String sql = """
        INSERT INTO issued_books (user_id, book_id, issue_date, status)
        VALUES (?, ?, ?, ?)
    """;

        try (Connection con = DBConnect.Connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, bookId);
            ps.setDate(3, Date.valueOf(LocalDate.now()));
            ps.setString(4, "ISSUED");

            ps.executeUpdate();
        }
    }

    public void createReturn(int userId, int bookId) throws SQLException {

        String sql = """
        INSERT INTO issued_books (user_id, book_id, return_date, status)
        VALUES (?, ?, ?, ?)
    """;

        try (Connection con = DBConnect.Connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, bookId);
            ps.setDate(3, Date.valueOf(LocalDate.now()));
            ps.setString(4, "Returned");

            ps.executeUpdate();
        }
    }


}
