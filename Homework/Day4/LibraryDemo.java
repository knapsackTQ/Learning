//Create Book with ID, title, author and availability. 
// Implement issueBook(), returnBook() and display().
//  Prevent issuing an already-issued book and returning a book that is already available.

package Homework.Day4;
class Book {
    private String bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    // Parameterized Constructor: new books start as available by default
    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    // Issue book only if it is currently available
    public void issueBook() {
        if (!isAvailable) {
            System.out.println("Action Denied: \"" + title + "\" (ID: " + bookId + ") is already issued.");
            return;
        }
        isAvailable = false;
        System.out.println("Success: \"" + title + "\" has been issued.");
    }

    // Return book only if it is currently issued
    public void returnBook() {
        if (isAvailable) {
            System.out.println("Action Denied: \"" + title + "\" (ID: " + bookId + ") is already available in the library.");
            return;
        }
        isAvailable = true;
        System.out.println("Success: \"" + title + "\" has been returned.");
    }

    // Display book details and current status
    public void display() {
        System.out.println("Book ID      : " + bookId);
        System.out.println("Title        : " + title);
        System.out.println("Author       : " + author);
        System.out.println("Availability : " + (isAvailable ? "Available" : "Issued"));
        System.out.println("----------------------------------------");
    }
}

public class LibraryDemo {
    public static void main(String[] args) {
        Book b1 = new Book("B101", "Effective Java", "Joshua Bloch");
        Book b2 = new Book("B102", "Clean Code", "Robert C. Martin");

        b1.display();

        b1.issueBook();    // Succeeds -> Status becomes Issued
        b1.issueBook();    // Blocked -> Already issued
        b1.display();

        b1.returnBook();   // Succeeds -> Status becomes Available
        b1.returnBook();   // Blocked -> Already available
        b1.display();

        b2.returnBook();   // Blocked -> Never issued
    }
}
