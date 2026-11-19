package ru.ranepa.library;

import ru.ranepa.library.application.port.LibraryService;
import ru.ranepa.library.application.port.ReaderService;
import ru.ranepa.library.infrastructure.ConsoleMenu;
import ru.ranepa.library.infrastructure.InMemoryLibraryItemRepository;
import ru.ranepa.library.infrastructure.InMemoryReaderRepository;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InMemoryLibraryItemRepository itemRepo = new InMemoryLibraryItemRepository();
        InMemoryReaderRepository readerRepo = new InMemoryReaderRepository();

        LibraryService libraryService = new LibraryService(itemRepo);
        ReaderService readerService = new ReaderService(readerRepo);

        Scanner scanner = new Scanner(System.in);
        ConsoleMenu menu = new ConsoleMenu(scanner, libraryService, readerService);
        menu.run();
    }
}
