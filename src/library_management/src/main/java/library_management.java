import DAO.BookDAO;
import DAO.IssueDAO;
import DAO.UserDAO;
import dbConnection.DBConnect;
import models.Book;
import models.User;

import javax.xml.transform.Result;
import java.io.IOException;
import java.math.BigInteger;
import java.sql.*;
import java.util.*;
import java.util.Date;

public class library_management {
    static void main(String[] args) {
        //        making the user object
        UserDAO user = new UserDAO();

        Scanner in = new Scanner(System.in);
        System.out.println("=========================");
        System.out.println("Welcome to the Library!");
        System.out.println("=========================");
        System.out.println("Enter your name");
        String name = in.nextLine();
        System.out.println("Enter mobile number");
        long number = in.nextLong();
        in.nextLine();
        System.out.println("Enter your email id");
        String email = in.nextLine();
        try{
            user.regiUser(name, email, number );

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }{

        }

//        making the books dao object
        BookDAO bookdao = new BookDAO();

//        making the issues dao object
        IssueDAO issue  = new IssueDAO();

        while (true){
            System.out.println("1. Buy a book");
            System.out.println("2. Return a book");
            System.out.println("3. View all books");
            System.out.println("4. Exit");
            int choice = in.nextInt();
            in.nextLine();
            switch(choice){
                case 1:
                    System.out.println("Enter the name of the book: ");
                    String book_name = in.nextLine();
//                    check if book is available!

                    Book temp_book =  bookdao.findbytitle(book_name);
                    int user_id = 0;
                    System.out.println("Confirm the issue? (y/n)");
                    String confirm= in.nextLine();
                    if (confirm.equalsIgnoreCase("Y")){
                       try{
                           if (temp_book != null ){

                               System.out.println("Enter your email: ");
                               String check_email = in.nextLine();
                               User temp_user = user.findByEmail(check_email);
                               System.out.println("Enter the number of copies required: ");
                               int required = in.nextInt();
                               in.nextLine();

                               int available = temp_book.getAvailableCopies();
                               if (available == 0) {System.out.println("Out of stock"); continue; }
                               int updated= available - required;
                               bookdao.updatecopies(temp_book.getId(), updated);
                               issue.createIssue(temp_user.getId(), temp_book.getId());
                               System.out.println("book issued successfully!");
                           }

                       } catch (SQLException e) {
                           throw new RuntimeException(e);
                       }
                    }else {
                        continue;
                    }
                    break;

                case 2:
                    System.out.println("Enter the name of the book to be returned: ");
                    String returned_book = in.nextLine();
                    try{
//                        find the book by title
                       Book book =  bookdao.findbytitle(returned_book );
                       if (book != null ){
                           System.out.println("Enter your email");
                           String temp_email = in.nextLine();
                           User u = user.findByEmail(temp_email);
                           int current_copy_count= book.getAvailableCopies();
                           int updated = current_copy_count+ 1;
                           bookdao.updatecopies(book.getId(), updated);
                           issue.createReturn(u.getId(), updated);
                           System.out.println("Book returned successfully!");


                       }
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }

                    break;

                case 3:
//                  display all the books from the db using result set

                    try{
                        bookdao.findall();
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    break;

                case 4:
                    System.exit(0);


            }
        }




    }
}
