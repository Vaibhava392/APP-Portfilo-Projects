public class Book {
    // Private attributes
    private String title;
    private String author;
    private String isbn;

    // Parameterized constructor
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    // Method to show book details
    public void showDetails() {
        System.out.println("Title: " + title + ", Author: " + author + ", ISBN: " + isbn);
    }

    // Getter method to return the book title
    public String getTitle() {
        return title;
    }
}
