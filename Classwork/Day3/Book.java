package Classwork.Day3;
public class Book {
    //Create a Book class with title,author and price.Initialize all fields using a parameterized constructor and display the details
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Book book = new Book("The Alchemist", "Paulo Coelho", 499.00);
        book.displayDetails();
    }
}
