package assignment4;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ContactManagementSystem {

    static ArrayList<Contact> contacts = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static final String FILE_NAME = "contacts.dat";

    // Add Contact
    public static void addContact() {

        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Phone : ");
        String phone = sc.nextLine();

        System.out.print("Enter Email : ");
        String email = sc.nextLine();

        contacts.add(new Contact(name, phone, email));

        System.out.println("Contact Added Successfully.");
    }

    // Search Contact
    public static void searchContact() {

        System.out.print("Enter Name : ");

        String name = sc.nextLine();

        for (Contact c : contacts) {

            if (c.getName().equalsIgnoreCase(name)) {

                c.display();
                return;
            }
        }

        System.out.println("Contact Not Found.");
    }

    // Update Contact
    public static void updateContact() {

        System.out.print("Enter Name : ");

        String name = sc.nextLine();

        for (Contact c : contacts) {

            if (c.getName().equalsIgnoreCase(name)) {

                System.out.print("Enter New Phone : ");
                c.setPhone(sc.nextLine());

                System.out.print("Enter New Email : ");
                c.setEmail(sc.nextLine());

                System.out.println("Contact Updated Successfully.");

                return;
            }
        }

        System.out.println("Contact Not Found.");
    }

    // Delete Contact
    public static void deleteContact() {

        System.out.print("Enter Name : ");

        String name = sc.nextLine();

        for (int i = 0; i < contacts.size(); i++) {

            if (contacts.get(i).getName().equalsIgnoreCase(name)) {

                contacts.remove(i);

                System.out.println("Contact Deleted Successfully.");

                return;
            }
        }

        System.out.println("Contact Not Found.");
    }

    // Save Contacts
    public static void saveContacts() {

        try {

            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream(FILE_NAME));

            out.writeObject(contacts);

            out.close();

            System.out.println("Contacts Saved Successfully.");

        }

        catch (IOException e) {

            System.out.println("Error Saving File.");
        }

    }

    // Load Contacts
    @SuppressWarnings("unchecked")
    public static void loadContacts() {

        try {

            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(FILE_NAME));

            contacts = (ArrayList<Contact>) in.readObject();

            in.close();

            System.out.println("Contacts Loaded Successfully.");

        }

        catch (Exception e) {

            System.out.println("No Saved Contacts Found.");
        }

    }

    // Display All Contacts
    public static void displayContacts() {

        if (contacts.isEmpty()) {

            System.out.println("No Contacts Available.");

            return;
        }

        for (Contact c : contacts) {

            c.display();
        }

    }

    public static void main(String[] args) {

        loadContacts();

        int choice;

        do {

            System.out.println("\n===== Contact Management System =====");

            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Display Contacts");
            System.out.println("6. Save Contacts");
            System.out.println("7. Exit");

            System.out.print("Enter Choice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:
                addContact();
                break;

            case 2:
                searchContact();
                break;

            case 3:
                updateContact();
                break;

            case 4:
                deleteContact();
                break;

            case 5:
                displayContacts();
                break;

            case 6:
                saveContacts();
                break;

            case 7:
                saveContacts();
                System.out.println("Thank You!");
                break;

            default:
                System.out.println("Invalid Choice.");

            }

        } while (choice != 7);

        sc.close();

    }

}