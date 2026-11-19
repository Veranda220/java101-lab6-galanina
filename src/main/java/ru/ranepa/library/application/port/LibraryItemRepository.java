package ru.ranepa.library.application.port;

import ru.ranepa.library.domain.LibraryItem;
import java.util.List;

public interface LibraryItemRepository {
    void add(LibraryItem item);
    List<LibraryItem> findAll();
}
