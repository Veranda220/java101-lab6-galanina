package ru.ranepa.library.infrastructure;

import ru.ranepa.library.application.port.LibraryItemRepository;
import ru.ranepa.library.domain.LibraryItem;
import java.util.ArrayList;
import java.util.List;

public class InMemoryLibraryItemRepository implements LibraryItemRepository {
    private List<LibraryItem> items = new ArrayList<>();

    public void add(LibraryItem item) {
        items.add(item);
    }

    public List<LibraryItem> findAll() {
        return items;
    }
}
