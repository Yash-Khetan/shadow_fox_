package models;

import java.time.LocalDate;

public class Issue {

    private int id;
    private int userId;
    private int bookId;
    private LocalDate issueDate;
    private LocalDate returnDate;
    private String status;


    public Issue(int id, int userId, int bookId,
                 LocalDate issueDate, LocalDate returnDate, String status) {
        this.id = id;
        this.userId = userId;
        this.bookId = bookId;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
        this.status = status;

    }

    public int getUserId() { return userId; }
    public int getBookId() { return bookId; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public String getStatus() {return status; }

}
