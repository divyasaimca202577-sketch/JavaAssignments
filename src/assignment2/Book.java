package assignment2;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private boolean issued;

    // Constructor
    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    // Getters
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public boolean isIssued() {
        return issued;
    }

    // Issue Book
    public void issueBook() {
        issued = true;
    }

    // Return Book
    public void returnBook() {
        issued = false;
    }

    // Display Book Details
    public void display() {

        System.out.println("-----------------------------");
        System.out.println("Book ID : " + bookId);
        System.out.println("Title   : " + title);
        System.out.println("Author  : " + author);

        if (issued)
            System.out.println("Status  : Issued");
        else
            System.out.println("Status  : Available");

        System.out.println("-----------------------------");
    }
}