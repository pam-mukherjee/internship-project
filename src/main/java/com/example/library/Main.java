package com.example.library;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Library library = new Library();

    public static void main(String[] args) {
        seedSample();
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                printMenu();
                String opt = sc.nextLine().trim();
                switch (opt) {
                    case "1":
                        addBook(sc);
                        break;
                    case "2":
                        listBooks();
                        break;
                    case "3":
                        findById(sc);
                        break;
                    case "4":
                        findByTitle(sc);
                        break;
                    case "5":
                        removeById(sc);
                        break;
                    case "0":
                        System.out.println("Goodbye.");
                        return;
                    default:
                        System.out.println("Unknown option.");
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Books Library");
        System.out.println("1) Add book");
        System.out.println("2) List books");
        System.out.println("3) Find by id");
        System.out.println("4) Search by title");
        System.out.println("5) Remove by id");
        System.out.println("0) Exit");
        System.out.print("Choose: ");
    }

    private static void addBook(Scanner sc) {
        System.out.print("Title: ");
        String title = sc.nextLine().trim();
        System.out.print("Author: ");
        String author = sc.nextLine().trim();
        System.out.print("Year: ");
        int year = readInt(sc);
        Book b = library.addBook(title, author, year);
        System.out.println("Added: " + b);
    }

    private static void listBooks() {
        List<Book> list = library.listBooks();
        if (list.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        for (Book b : list) System.out.println(b);
    }

    private static void findById(Scanner sc) {
        System.out.print("ID: ");
        int id = readInt(sc);
        Book b = library.findById(id);
        if (b == null) System.out.println("Not found."); else System.out.println(b);
    }

    private static void findByTitle(Scanner sc) {
        System.out.print("Title query: ");
        String q = sc.nextLine().trim();
        List<Book> res = library.findByTitle(q);
        if (res.isEmpty()) System.out.println("No matches."); else res.forEach(System.out::println);
    }

    private static void removeById(Scanner sc) {
        System.out.print("ID to remove: ");
        int id = readInt(sc);
        boolean ok = library.removeById(id);
        System.out.println(ok ? "Removed." : "No such book.");
    }

    private static int readInt(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a number: ");
            }
        }
    }

    private static void seedSample() {
        library.addBook("Clean Code", "Robert C. Martin", 2008);
        library.addBook("Effective Java", "Joshua Bloch", 2018);
    }
}
