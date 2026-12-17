package ru.ranepa.library.infrastructure;

import ru.ranepa.library.application.LibraryItemRepository;
import ru.ranepa.library.domain.LibraryItem;
import java.util.ArrayList;
import java.util.List;

public class InMemoryLibraryItemRepository implements LibraryItemRepository {
    private final List<LibraryItem> items = new ArrayList<>();

    @Override
    public void add(LibraryItem item) {
        items.add(item);
    }

    @Override
    public List<LibraryItem> findAll() {
        return items;
    }

    @Override
    public LibraryItem findByTitle(String title) {
        for (LibraryItem item : items) {
            if (item.getTitle().equalsIgnoreCase(title)) {
                return item;
            }
        }
        return null;
    }
}