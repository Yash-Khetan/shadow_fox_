package models;

public class Book {

    private int id;
    private String title;
    private String author;
    private int total_copies;
    private int available_copies;

    public Book(int id, String title, String author, int totalCopies, int availableCopies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.total_copies = totalCopies;
        this.available_copies = availableCopies;
    }

    // getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getTotalCopies() { return total_copies; }
    public int getAvailableCopies() { return available_copies; }

    // setters (optional, depending on design)
}
