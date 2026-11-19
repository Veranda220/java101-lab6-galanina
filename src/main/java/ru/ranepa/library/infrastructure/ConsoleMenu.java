package ru.ranepa.library.infrastructure;

import ru.ranepa.library.application.port.LibraryService;
import ru.ranepa.library.application.port.ReaderService;
import java.util.Scanner;

public class ConsoleMenu {
    private Scanner scanner;
    private LibraryService libraryService;
    private ReaderService readerService;

    public ConsoleMenu(Scanner scanner, LibraryService libraryService, ReaderService readerService) {
        this.scanner = scanner;
        this.libraryService = libraryService;
        this.readerService = readerService;
    }

    public void run() {
        while (true) {
            System.out.println("1 - добавить единицу фонда");
            System.out.println("2 - добавить читателя");
            System.out.println("3 - показать весь фонд");
            System.out.println("4 - показать всех читателей");
            System.out.println("0 - выход");
            System.out.print("Выберите: ");

            int command = scanner.nextInt();
            scanner.nextLine();

            if (command == 1) {
                System.out.print("Название: ");
                libraryService.addItem(scanner.nextLine());
            } else if (command == 2) {
                System.out.print("Имя: ");
                readerService.addReader(scanner.nextLine());
            } else if (command == 3) {
                libraryService.showAll();
            } else if (command == 4) {
                readerService.showAll();
            } else if (command == 0) {
                break;
            } else {
                System.out.println("Неизвестная команда");
            }
        }
    }
}
