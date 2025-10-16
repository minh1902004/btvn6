package day6.btvn;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class User {
    private String userId;
    private String name;
    private ArrayList<Book> borrowedBooks;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrow(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    public void displayUserInfo() {
        System.out.println("UserID: " + userId + " | Name: " + name);
        System.out.println("Borrowed Books:");
        if (borrowedBooks.isEmpty()) {
            System.out.println("  None");
        } else {
            for (Book b : borrowedBooks) {
                System.out.println("  - " + b.getTitle());
            }
        }
    }
}
