package day6.btvn;

public class Book
{
   private String bookID;
   private String title;
    private String author;
    private boolean isBorrowed;
    public Book (String bookID, String title, String author) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    public String getBookID() {
        return bookID;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }
    public boolean isBorrowed() {
        return isBorrowed;
    }
    public  void  borrowBook() {
        isBorrowed = true;
    }
    public void returnBook() {
        isBorrowed = false;
    }
    public void displayInfo() {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Status: " + (isBorrowed ? "Borrowed" : "Available"));
    }
}
