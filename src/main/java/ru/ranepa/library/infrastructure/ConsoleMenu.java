package ru.ranepa.library.infrastructure;

import ru.ranepa.library.application.port.LibraryService;
import ru.ranepa.library.domain.Book;
import ru.ranepa.library.domain.Magazine;
import ru.ranepa.library.domain.Reader;
import java.util.Scanner;

public class ConsoleMenu {
    private Scanner scanner;
    private LibraryService service;

    public ConsoleMenu(Scanner scanner, LibraryService service) {
        this.scanner = scanner;
        this.service = service;
    }

    public void run() {
        while (true) {
            System.out.println("\n--- LIBRARY ---");
            System.out.println("1 - Add book");
            System.out.println("2 - Add magazine");
            System.out.println("3 - Add reader");
            System.out.println("4 - Show all items");
            System.out.println("5 - Show available");
            System.out.println("6 - Search by title");
            System.out.println("7 - Issue item");
            System.out.println("8 - Return item");
            System.out.println("9 - Statistics");
            System.out.println("0 - Exit");
            System.out.print("Choose: ");

            String input = scanner.nextLine();
            int command;
            try { command = Integer.parseInt(input); } catch (Exception e) { System.out.println("Error: enter a number!"); continue; }

            try {
                if (command == 1) {
                    System.out.print("Title: "); String t = scanner.nextLine();
                    System.out.print("Number: "); int inv = Integer.parseInt(scanner.nextLine());
                    System.out.print("Author: "); String a = scanner.nextLine();
                    System.out.print("Year: "); int y = Integer.parseInt(scanner.nextLine());
                    service.addItem(new Book(t, inv, a, y));
                } else if (command == 2) {
                    System.out.print("Title: "); String t = scanner.nextLine();
                    System.out.print("Number: "); int inv = Integer.parseInt(scanner.nextLine());
                    System.out.print("Issue: "); int iss = Integer.parseInt(scanner.nextLine());
                    System.out.print("Month: "); String m = scanner.nextLine();
                    service.addItem(new Magazine(t, inv, iss, m));
                } else if (command == 3) {
                    System.out.print("Name: "); String n = scanner.nextLine();
                    System.out.print("Ticket: "); int tick = Integer.parseInt(scanner.nextLine());
                    service.addReader(new Reader(n, tick));
                } else if (command == 4) { service.showAllItems(); }
                else if (command == 5) { service.showAvailableItems(); }
                else if (command == 6) { System.out.print("Query: "); service.searchByTitleOrAuthor(scanner.nextLine()); }
                else if (command == 7) {
                    System.out.print("Inventory number: "); int inv = Integer.parseInt(scanner.nextLine());
                    System.out.print("Ticket number: "); int tick = Integer.parseInt(scanner.nextLine());
                    service.issueItem(inv, tick);
                } else if (command == 8) {
                    System.out.print("Inventory number: "); int inv = Integer.parseInt(scanner.nextLine());
                    service.returnItem(inv);
                } else if (command == 9) { service.showStatistics(); }
                else if (command == 0) { break; }
            } catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }
        }
    }
}
