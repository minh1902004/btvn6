package day6.btvn;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Thêm sách
        library.addBook(new Book("B1", "Java Programming", "Nguyen Van A"));
        library.addBook(new Book("B2", "Database Systems", "Tran Van B"));

        // Thêm người dùng
        library.addUser(new User("U1", "Minh"));
        library.addUser(new User("U2", "Lan"));

        // Hiển thị ban đầu
        library.displayAllBooks();
        library.displayAllUsers();

        // Mượn & trả sách
        library.borrowBook("U1", "B1");
        library.borrowBook("U2", "B1"); // đã mượn rồi
        library.returnBook("U1", "B1");
        library.borrowBook("U2", "B1"); // giờ mới mượn được

        // Hiển thị kết quả cuối
        library.displayAllBooks();
        library.displayAllUsers();
    }
}
