import java.util.Scanner;

class LibraryBook {
    // Data Members
    private int bookID;
    private String title;
    private String author;
    private boolean isIssued;
    private static int totalIssued = 0; // Tracks total issued books

    // Constructor
    public LibraryBook(int bookID, String title, String author) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    // Issue a book if available
    public void issueBook() {
        if (!isIssued) {
            isIssued = true;
            totalIssued++;
            System.out.println("Book issued successfully!");
        } else {
            System.out.println("Book is already issued.");
        }
    }

    // Return a book
    public void returnBook() {
        if (isIssued) {
            isIssued = false;
            totalIssued--;
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("Book was not issued.");
        }
    }

    // Display book details
    public void displayBookInfo() {
        System.out.println("\nBook ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Status: " + (isIssued ? "Issued" : "Available"));
    }

    // Getter for book ID
    public int getBookID() {
        return bookID;
    }

    // Getter for availability
    public boolean isAvailable() {
        return !isIssued;
    }

    // Static method to display total issued books
    public static void displayTotalIssued() {
        System.out.println("Total Books Issued: " + totalIssued);
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Creating some sample books
        LibraryBook book1 = new LibraryBook(101, "The Great Gatsby", "F. Scott Fitzgerald");
        LibraryBook book2 = new LibraryBook(102, "To Kill a Mockingbird", "Harper Lee");
        LibraryBook book3 = new LibraryBook(103, "1984", "George Orwell");

        LibraryBook[] books = {book1, book2, book3};

        int choice;
        do {
            System.out.println("\n----- Library Management Menu -----");
            System.out.println("1. Issue a Book");
            System.out.println("2. Return a Book");
            System.out.println("3. Display Book Details");
            System.out.println("4. View Total Issued Books");
            System.out.println("5. Search Book by ID");
            System.out.println("6. List All Available Books");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID to issue: ");
                    int issueID = sc.nextInt();
                    boolean foundIssue = false;
                    for (LibraryBook b : books) {
                        if (b.getBookID() == issueID) {
                            b.issueBook();
                            foundIssue = true;
                            break;
                        }
                    }
                    if (!foundIssue) {
                        System.out.println("Book not found!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Book ID to return: ");
                    int returnID = sc.nextInt();
                    boolean foundReturn = false;
                    for (LibraryBook b : books) {
                        if (b.getBookID() == returnID) {
                            b.returnBook();
                            foundReturn = true;
                            break;
                        }
                    }
                    if (!foundReturn) {
                        System.out.println("Book not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID to display details: ");
                    int displayID = sc.nextInt();
                    boolean foundDisplay = false;
                    for (LibraryBook b : books) {
                        if (b.getBookID() == displayID) {
                            b.displayBookInfo();
                            foundDisplay = true;
                            break;
                        }
                    }
                    if (!foundDisplay) {
                        System.out.println("Book not found!");
                    }
                    break;

                case 4:
                    LibraryBook.displayTotalIssued();
                    break;

                case 5:
                    System.out.print("Enter Book ID to search: ");
                    int searchID = sc.nextInt();
                    boolean foundSearch = false;
                    for (LibraryBook b : books) {
                        if (b.getBookID() == searchID) {
                            b.displayBookInfo();
                            foundSearch = true;
                            break;
                        }
                    }
                    if (!foundSearch) {
                        System.out.println("Book not found!");
                    }
                    break;

                case 6:
                    System.out.println("\nAvailable Books:");
                    boolean anyAvailable = false;
                    for (LibraryBook b : books) {
                        if (b.isAvailable()) {
                            b.displayBookInfo();
                            anyAvailable = true;
                        }
                    }
                    if (!anyAvailable) {
                        System.out.println("No books available.");
                    }
                    break;

                case 7:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 7);

        sc.close();
    }
}

 
 
 
 

