package ru.ranepa.library;

import ru.ranepa.library.application.LibraryService;
import ru.ranepa.library.infrastructure.ConsoleMenu;
import ru.ranepa.library.infrastructure.InMemoryLibraryItemRepository;
import ru.ranepa.library.infrastructure.InMemoryReaderRepository;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            System.out.println("Ошибка кодировки");
        }

        Scanner scanner = new Scanner(System.in);
        InMemoryLibraryItemRepository itemRepo = new InMemoryLibraryItemRepository();
        InMemoryReaderRepository readerRepo = new InMemoryReaderRepository();
        LibraryService service = new LibraryService(itemRepo, readerRepo);
        ConsoleMenu menu = new ConsoleMenu(scanner, service);
        menu.run();
    }
}

