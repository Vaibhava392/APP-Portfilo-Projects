import java.util.*;

public class Library {
    // Private attributes
    private String name;
    private List<Book> books;

    // Constructor to initialize library name and list
    public Library(String name) {
        this.name = name;
        this.books = new ArrayList<>();  // Initialize the list of books
    }

    // Method to add a book to the library
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added book '" + book.getTitle() + "' to " + name + " Library");
    }

    // Method to show all books in the library
    public void showBooks() {
        System.out.println("Books in " + name + " Library:");
        for (Book book : books) {
            book.showDetails();
        }
    }
}
