package ru.ranepa.library.infrastructure;

import ru.ranepa.library.application.LibraryService;
import ru.ranepa.library.domain.Book;
import ru.ranepa.library.domain.Magazine;
import ru.ranepa.library.domain.Reader;
import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner;
    private final LibraryService service;

    public ConsoleMenu(Scanner scanner, LibraryService service) {
        this.scanner = scanner;
        this.service = service;
    }

    public void run() {
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("1 - добавить книгу");
            System.out.println("2 - добавить журнал");
            System.out.println("3 - добавить читателя");
            System.out.println("4 - показать весь фонд");
            System.out.println("5 - показать доступные");
            System.out.println("6 - поиск по названию");
            System.out.println("7 - выдать единицу фонда");
            System.out.println("8 - принять возврат");
            System.out.println("9 - статистика");
            System.out.println("0 - выход");
            System.out.print("Выберите пункт: ");

            int command = scanner.nextInt();
            scanner.nextLine();

            if (command == 1) {
                System.out.print("Название: ");
                String t = scanner.nextLine();
                System.out.print("Инвентарный номер: ");
                int inv = Integer.parseInt(scanner.nextLine());
                System.out.print("Автор: ");
                String a = scanner.nextLine();
                System.out.print("Год: ");
                int y = Integer.parseInt(scanner.nextLine());
                service.addItem(new Book(t, inv, a, y));
                System.out.println("Книга добавлена.");
            } else if (command == 2) {
                System.out.print("Название: ");
                String t = scanner.nextLine();
                System.out.print("Инвентарный номер: ");
                int inv = Integer.parseInt(scanner.nextLine());
                System.out.print("Выпуск: ");
                int iss = Integer.parseInt(scanner.nextLine());
                System.out.print("Месяц: ");
                String m = scanner.nextLine();
                service.addItem(new Magazine(t, inv, iss, m));
                System.out.println("Журнал добавлен.");
            } else if (command == 3) {
                System.out.print("Имя: ");
                String n = scanner.nextLine();
                System.out.print("Номер билета: ");
                int tick = Integer.parseInt(scanner.nextLine());
                service.addReader(new Reader(n, tick));
                System.out.println("Читатель добавлен.");
            } else if (command == 4) {
                service.showAllItems();
            } else if (command == 5) {
                service.showAvailableItems();
            } else if (command == 6) {
                System.out.print("Запрос: ");
                service.searchByTitleOrAuthor(scanner.nextLine());
            } else if (command == 7) {
                System.out.print("Инвентарный номер: ");
                int inv = Integer.parseInt(scanner.nextLine());
                System.out.print("Номер билета: ");
                int tick = Integer.parseInt(scanner.nextLine());
                service.issueItem(inv, tick);
            } else if (command == 8) {
                System.out.print("Инвентарный номер: ");
                int inv = Integer.parseInt(scanner.nextLine());
                service.returnItem(inv);
            } else if (command == 9) {
                service.showStatistics();
            } else if (command == 0) {
                running = false;
            } else {
                System.out.println("Неверный пункт меню.");
            }
        }
    }
}