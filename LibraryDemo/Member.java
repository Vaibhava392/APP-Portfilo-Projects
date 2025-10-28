import java.util.*;

public class Member {
    // Private attributes
    private String name;
    private List<Book> borrowedBooks;

    // Constructor to initialize member name and borrowed books list
    public Member(String name) {
        this.name = name;
        this.borrowedBooks = new ArrayList<>();  // Initialize borrowedBooks list
    }

    // Method to borrow a book from the library
    public void borrowBook(Book book) {
        borrowedBooks.add(book);
        System.out.println(name + " borrowed book: " + book.getTitle());
    }

    // Method to show all borrowed books
    public void showBorrowedBooks() {
        System.out.println("Books borrowed by " + name + ":");
        for (Book book : borrowedBooks) {
            book.showDetails();
        }
    }
}
