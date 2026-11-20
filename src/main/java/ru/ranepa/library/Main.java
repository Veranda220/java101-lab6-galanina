package ru.ranepa.library;

import ru.ranepa.library.application.port.LibraryService;
import ru.ranepa.library.infrastructure.ConsoleMenu;
import ru.ranepa.library.infrastructure.InMemoryLibraryItemRepository;
import ru.ranepa.library.infrastructure.InMemoryReaderRepository;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the city library!");

        InMemoryLibraryItemRepository itemRepo = new InMemoryLibraryItemRepository();
        InMemoryReaderRepository readerRepo = new InMemoryReaderRepository();

        LibraryService service = new LibraryService(itemRepo, readerRepo);

        Scanner scanner = new Scanner(System.in);
        ConsoleMenu menu = new ConsoleMenu(scanner, service);
        menu.run();
    }
}

