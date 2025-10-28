public class LibraryDemo {
    public static void main(String[] args) {
        // Step 1 - Create a Library object
        Library lib = new Library("Central City");

        // Step 2 - Create 3 Book objects with sample data
        Book book1 = new Book("Java Basics", "John Doe", "12345");
        Book book2 = new Book("Advanced Java", "Jane Smith", "67890");
        Book book3 = new Book("Java Design Patterns", "Jim Brown", "11223");

        // Step 3 - Add books to the library using addBook()
        lib.addBook(book1);
        lib.addBook(book2);
        lib.addBook(book3);

        // Step 4 - Display all books in the library using showBooks()
        lib.showBooks();

        // Step 5 - Create a Member object (e.g., new Member("Ravi"))
        Member member = new Member("Ravi");

        // Step 6 - Borrow 2 books using borrowBook()
        member.borrowBook(book1);
        member.borrowBook(book2);

        // Step 7 - Display borrowed books using showBorrowedBooks()
        member.showBorrowedBooks();
    }
}
