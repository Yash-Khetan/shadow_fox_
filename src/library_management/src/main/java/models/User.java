package models;

import java.util.Date;

//schema of the user in pg
/// name, email, number,  book issued, issue date, return date
public class User {
    private int id;
    private String name;
    private String email;
    private Long number;


    public User(int id, String name, String email, Long number) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.number = number;
    }

    public String getEmail() {
        return email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getNumber() {
        return number;
    }

    public void setNumber(Long number) {
        this.number = number;
    }


}
