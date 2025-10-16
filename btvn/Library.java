package day6.btvn;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(Book book) {
        if (findBook(book.getBookID()) != null) {
            System.out.println("Book already exists!");
        } else {
            books.add(book);
            System.out.println(book.getTitle() + " has been added!");
        }
    }

    public void removeBook(String bookId) {
        Book book = findBook(bookId);
        if (book != null) {
            books.remove(book);
            System.out.println(book.getTitle() + " has been removed!");
        } else {
            System.out.println("Book not found!");
        }
    }

    public Book findBook(String bookId) {
        for (Book b : books) {
            if (b.getBookID().equalsIgnoreCase(bookId)) {
                return b;
            }
        }
        return null;
    }

    public void addUser(User user) {
        if (findUser(user.getUserId()) != null) {
            System.out.println("User already exists!");
        } else {
            users.add(user);
            System.out.println(user.getName() + " has been added!");
        }
    }

    public void removeUser(String userId) {
        User user = findUser(userId);
        if (user != null) {
            users.remove(user);
            System.out.println(user.getName() + " has been removed!");
        } else {
            System.out.println("User not found!");
        }
    }

    public User findUser(String userId) {
        for (User u : users) {
            if (u.getUserId().equalsIgnoreCase(userId)) {
                return u;
            }
        }
        return null;
    }

    public void borrowBook(String userId, String bookId) {
        User user = findUser(userId);
        Book book = findBook(bookId);

        if (user == null || book == null) {
            System.out.println("User or Book not found!");
            return;
        }

        if (book.isBorrowed()) {
            System.out.println("Book is already borrowed!");
            return;
        }

        user.borrow(book);
        book.borrowBook();
        System.out.println(user.getName() + " borrowed \"" + book.getTitle() + "\"");
    }

    public void returnBook(String userId, String bookId) {
        User user = findUser(userId);
        Book book = findBook(bookId);

        if (user == null || book == null) {
            System.out.println("User or Book not found!");
            return;
        }

        if (!book.isBorrowed()) {
            System.out.println("This book was not borrowed!");
            return;
        }

        user.returnBook(book);
        book.returnBook();
        System.out.println(user.getName() + " returned \"" + book.getTitle() + "\"");
    }

    public void displayAllBooks() {
        System.out.println("\nList of all books:");
        if (books.isEmpty()) {
            System.out.println("No books in library.");
        } else {
            for (Book b : books) {
                b.displayInfo();
            }
        }
    }

    public void displayAllUsers() {
        System.out.println("\nList of all users:");
        if (users.isEmpty()) {
            System.out.println("No users in library.");
        } else {
            for (User u : users) {
                u.displayUserInfo();
            }
        }
    }
}
