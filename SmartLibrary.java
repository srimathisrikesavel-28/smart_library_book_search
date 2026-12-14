
import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;

class Book {
    int id;
    String title;
    String author;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    void display() {
        System.out.println(id + " | " + title + " | " + author);
    }
}

public class SmartLibrary {

    static Book[] books = {
        new Book(101, "Java Programming", "James Gosling"),
        new Book(102, "Python Basics", "Guido Rossum"),
        new Book(103, "Data Structures", "Mark Allen"),
        new Book(104, "Database Systems", "Elmasri"),
        new Book(105, "Computer Networks", "Tanenbaum")
    };

    static Scanner sc = new Scanner(System.in);

    static void displayBooks() {
        for (Book b : books) {
            b.display();
        }
    }

    static void searchBook() {
        System.out.print("Enter book title: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Book b : books) {
            if (b.title.equalsIgnoreCase(name)) {
                System.out.println("Book Found!");
                b.display();
                found = true;
            }
        }

        if (!found)
            System.out.println("Book Not Found!");
    }

    static void searchAuthor() {
        System.out.print("Enter author name: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Book b : books) {
            if (b.author.equalsIgnoreCase(name)) {
                b.display();
                found = true;
            }
        }

        if (!found)
            System.out.println("Author Not Found!");
    }

    static void sortBooks() {
        Arrays.sort(books,
            Comparator.comparing(b -> b.title.toLowerCase()));

        System.out.println("Books Sorted Successfully!");
        displayBooks();
    }

    static void searchByID() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        int low = 0;
        int high = books.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (books[mid].id == id) {
                System.out.println("Book Found!");
                books[mid].display();
                return;
            } else if (books[mid].id < id) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Book Not Found!");
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== SMART LIBRARY BOOK SEARCH =====");
            System.out.println("1. Display All Books");
            System.out.println("2. Search Book by Title");
            System.out.println("3. Search Book by Author");
            System.out.println("4. Sort Books");
            System.out.println("5. Search Book by ID");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    displayBooks();
                    break;
                case 2:
                    searchBook();
                    break;
                case 3:
                    searchAuthor();
                    break;
                case 4:
                    sortBooks();
                    break;
                case 5:
                    searchByID();
                    break;
                case 6:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
