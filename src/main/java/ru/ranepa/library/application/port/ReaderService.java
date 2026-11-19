package ru.ranepa.library.application.port;

import ru.ranepa.library.domain.Reader;
import java.util.List;

public class ReaderService {
    private ReaderRepository repository;

    public ReaderService(ReaderRepository repository) {
        this.repository = repository;
    }

    public void addReader(String name) {
        Reader reader = new Reader(name);
        repository.add(reader);
        System.out.println("Читатель добавлен!");
    }

    public void showAll() {
        List<Reader> readers = repository.findAll();
        if (readers.isEmpty()) {
            System.out.println("Читателей нет.");
        } else {
            for (Reader reader : readers) {
                System.out.println("Читатель: " + reader.getName());
            }
        }
    }
}
