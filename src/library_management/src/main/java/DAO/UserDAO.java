package DAO;

import dbConnection.DBConnect;
import models.Book;
import models.User;

import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.net.URL;
import java.sql.*;
import java.util.Calendar;

public class UserDAO {
    public void regiUser(String name, String email,  long number) throws SQLException {
        String sql = "INSERT INTO users (name, email, phone_number) VALUES (?, ?, ?)";

        try (
                Connection con = DBConnect.Connect();
                PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setLong(3, number);
            stmt.executeUpdate();
            System.out.println("User stored!");
        } catch (
                SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public User findByEmail(String email) throws SQLException {

        String sql = "SELECT * FROM users WHERE email = ?";

        try (Connection con = DBConnect.Connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, email);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getLong("phone_number")
                );
            }
        }

        return null;
    }


}
