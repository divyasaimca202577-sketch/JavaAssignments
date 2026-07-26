package assignment2;

import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagementSystem {

    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add Book
    public static void addBook() {

        System.out.print("Enter Book ID : ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Title : ");
        String title = sc.nextLine();

        System.out.print("Enter Author : ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));

        System.out.println("Book Added Successfully.");
    }

    // Issue Book
    public static void issueBook() {

        System.out.print("Enter Book ID : ");
        int id = sc.nextInt();

        for (Book b : books) {

            if (b.getBookId() == id) {

                if (b.isIssued()) {
                    System.out.println("Book is already issued.");
                } else {
                    b.issueBook();
                    System.out.println("Book Issued Successfully.");
                }

                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    // Return Book
    public static void returnBook() {

        System.out.print("Enter Book ID : ");
        int id = sc.nextInt();

        for (Book b : books) {

            if (b.getBookId() == id) {

                if (!b.isIssued()) {
                    System.out.println("Book is already available.");
                } else {
                    b.returnBook();
                    System.out.println("Book Returned Successfully.");
                }

                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    // Search by ID
    public static void searchById() {

        System.out.print("Enter Book ID : ");
        int id = sc.nextInt();

        for (Book b : books) {

            if (b.getBookId() == id) {

                b.display();
                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    // Search by Title
    public static void searchByTitle() {

        sc.nextLine();

        System.out.print("Enter Title : ");
        String title = sc.nextLine();

        for (Book b : books) {

            if (b.getTitle().equalsIgnoreCase(title)) {

                b.display();
                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    // Display Available Books
    public static void displayAvailableBooks() {

        boolean found = false;

        for (Book b : books) {

            if (!b.isIssued()) {

                b.display();
                found = true;
            }
        }

        if (!found)
            System.out.println("No Available Books.");
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Search Book by ID");
            System.out.println("5. Search Book by Title");
            System.out.println("6. Display Available Books");
            System.out.println("7. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    issueBook();
                    break;

                case 3:
                    returnBook();
                    break;

                case 4:
                    searchById();
                    break;

                case 5:
                    searchByTitle();
                    break;

                case 6:
                    displayAvailableBooks();
                    break;

                case 7:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}