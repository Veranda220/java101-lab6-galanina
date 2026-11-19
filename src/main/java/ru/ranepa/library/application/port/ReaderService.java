package ru.ranepa.library.application.port;

import ru.ranepa.library.domain.Reader;

public class ReaderService {
    private ReaderRepository repository;

    public ReaderService(ReaderRepository repository) {
        this.repository = repository;
    }

    public void addReader(String name) {
        // TODO: добавить читателя
    }

    public void showAll() {
        // TODO: показать читателей
    }
}
