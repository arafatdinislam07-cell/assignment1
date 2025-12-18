import java.util.ArrayList;
import java.util.Scanner;

public class LibraryApp {

    private ArrayList<Book> books = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            System.out.println("\nWelcome to Library App!");
            System.out.println("1. Print all books");
            System.out.println("2. Add new book");
            System.out.println("3. Search books by title");
            System.out.println("4. Borrow a book");
            System.out.println("5. Return a book");
            System.out.println("6. Delete a book by id");
            System.out.println("7. Quit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> printAllBooks();
                case 2 -> addBook();
                case 3 -> searchBooks();
                case 4 -> borrowBook();
                case 5 -> returnBook();
                case 6 -> deleteBook();
                case 7 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private void printAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library");
            return;
        }
        for (Book b : books) {
            System.out.println(b);
        }
    }

    private void addBook() {
        System.out.print("Title: ");
        String title = scanner.nextLine();

        System.out.print("Author: ");
        String author = scanner.nextLine();

        System.out.print("Year: ");
        int year = scanner.nextInt();
        scanner.nextLine();

        books.add(new Book(title, author, year));
        System.out.println("Book added!");
    }

    private void searchBooks() {
        System.out.print("Enter title part: ");
        String part = scanner.nextLine().toLowerCase();

        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(part)) {
                System.out.println(b);
            }
        }
    }

    private void borrowBook() {
        System.out.print("Book id: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Book b : books) {
            if (b.getId() == id) {
                if (b.isAvailable()) {
                    b.markAsBorrowed();
                    System.out.println("Book borrowed!");
                } else {
                    System.out.println("Already borrowed!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    private void returnBook() {
        System.out.print("Book id: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Book b : books) {
            if (b.getId() == id) {
                b.markAsReturned();
                System.out.println("Book returned!");
                return;
            }
        }
        System.out.println("Book not found!");
    }

    private void deleteBook() {
        System.out.print("Book id: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        books.removeIf(b -> b.getId() == id);
        System.out.println("Book deleted if existed.");
    }

    public static void main(String[] args) {
        new LibraryApp().run();
    }
}