package ru.ranepa.library.application.port;

import ru.ranepa.library.domain.LibraryItem;
import java.util.List;

public class LibraryService {
    private LibraryItemRepository repository;

    public LibraryService(LibraryItemRepository repository) {
        this.repository = repository;
    }

    public void addItem(String title) {
        LibraryItem item = new LibraryItem(title);
        repository.add(item);
        System.out.println("Книга добавлена!");
    }

    public void showAll() {
        List<LibraryItem> items = repository.findAll();
        if (items.isEmpty()) {
            System.out.println("Фонд пуст.");
        } else {
            for (LibraryItem item : items) {
                System.out.println("Книга: " + item.getTitle());
            }
        }
    }
}
