package beginner;

import java.util.ArrayList;
import java.util.Scanner;

public class contact_management {
     static void main(String[] args) {
        Scanner in =  new Scanner(System.in);
//        array of users
         ArrayList<User> contacts = new ArrayList<>();

//        setting the user credentials

        while (true){
            System.out.println("========================");
            System.out.println("Enter your choice");
            System.out.println("1. Add a contact");
            System.out.println("2. Get all user details");
            System.out.println("3. Delete contact");
            System.out.println("4. Edit details ");
            System.out.println("5. Exit ");
            System.out.println("=========================");
            int choice= in.nextInt();
            in.nextLine();

            switch (choice){
                case 1:
                    User new_user = new User();
                    System.out.println("Enter your name: ");
                    String new_name = in.nextLine();
                    System.out.println("Enter your mobile number: ");
                    long new_number = in.nextLong();
                    in.nextLine();
                    System.out.println("Enter your email_id: ");
                    String new_email = in.nextLine();
//                    setting the user details
                    new_user.setName(new_name);
                    new_user.setNumber(new_number);
                    new_user.setEmail(new_email);
                    contacts.add(new_user);
                    break;

                case 2 :
                    for (User u : contacts) {
                        System.out.println("======================");
                        System.out.println("Name: " + u.getName());
                        System.out.println("Number: " + u.getNumber());
                        System.out.println("Email: " +u.getEmail());
                        System.out.println("\n");
                    }
                    break;
                case 3:
                    System.out.println("Enter the name of the contact to be deleted: ");
                    String delete_name = in.nextLine();
                    boolean userexists = false;
                    for (User u : contacts){
                        if (u.getName().equalsIgnoreCase(delete_name)) {
                            userexists = true;
                            contacts.remove(u);
                            break;
                        }
                    }
                    if (userexists) System.out.println("Contact removed");
                    else System.out.println("No such user exists");
                    break;

                case 4:
                    System.out.println("Enter the name of the user to be edited: ");
                    String search_name = in.nextLine();
                    searchUser:
                    for (User u : contacts){
                        if (u.getName().equalsIgnoreCase(search_name)) {
                            System.out.println("Enter the details to be edited");
                            boolean istrue = true;
                            while(istrue){
                                System.out.println("1. Name");
                                System.out.println("2. Number");
                                System.out.println("3. Email");
                                System.out.println("4. Exit");
                                int choose = in.nextInt();
                                in.nextLine();
                                switch(choose){
                                    case 1:
                                        System.out.println("Enter the new name: ");
                                        String edited_name = in.nextLine();
                                        u.setName(edited_name);
                                        break;

                                    case 2:
                                        System.out.println("Enter the new number");
                                        long edited_number = in.nextLong();
                                        u.setNumber(edited_number);
                                        break;

                                    case 3:
                                        System.out.println("Enter the new email");
                                        String edited_email = in.nextLine();
                                        u.setEmail(edited_email);
                                        break;

                                    case 4:
                                        istrue = false;
                                        break searchUser;

                                }
                            }

                        }
                    }
                    break;


                case 5:
                    System.exit(0);

            }
        }



    }
}

class User {
    private String name;
    private long number;
    private String email ;

    public long getNumber() {
        return number;
    }

    public void setNumber(long number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
