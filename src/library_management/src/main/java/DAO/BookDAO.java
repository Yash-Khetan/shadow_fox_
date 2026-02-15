package DAO;

import dbConnection.DBConnect;
import models.Book;

import javax.xml.transform.Result;
import java.sql.*;

public class BookDAO {
    public Book findbytitle(String title) {
        String sql = "SELECT * FROM books WHERE LOWER(title) = LOWER(?)";
        try{
            Connection con = DBConnect.Connect();
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, title);
            ResultSet rs = pst.executeQuery();
            if (rs.next()){
                return new Book (
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("total_copies"),
                        rs.getInt("available_copies")
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null ;

    }

    public Book findall() throws SQLException {
        String sql = "SELECT * from books";

            Connection con = DBConnect.Connect();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()){
                System.out.print(rs.getString("title") + "  |");
                System.out.print(rs.getString("author") + " |");
                System.out.println(rs.getInt("available_copies") +" |");
            }
            return null ;


    }

    public void updatecopies(int  book_id, int updated_copies) throws SQLException{
        String sql = "UPDATE books SET available_copies = ? WHERE id = ?";

            Connection con  = DBConnect.Connect();
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1,updated_copies);
            pst.setInt(2,book_id);
            pst.executeUpdate();


    }
}
