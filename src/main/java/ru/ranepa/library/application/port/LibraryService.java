package ru.ranepa.library.application.port;

import ru.ranepa.library.domain.LibraryItem;

public class LibraryService {
    private LibraryItemRepository repository;

    public LibraryService(LibraryItemRepository repository) {
        this.repository = repository;
    }

    public void addItem(String title) {
        // TODO: добавить единицу фонда
    }

    public void showAll() {
        // TODO: показать весь фонд
    }
}
