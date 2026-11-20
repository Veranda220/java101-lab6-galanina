package ru.ranepa.library.application.port;

import ru.ranepa.library.domain.Reader;
import java.util.List;

public class ReaderService {
    private ReaderRepository repository;

    public ReaderService(ReaderRepository repository) {
        this.repository = repository;
    }

    public void addReader(String name, int ticketNumber) {
        Reader reader = new Reader(name, ticketNumber);
        repository.add(reader);
        System.out.println("Reader added!");
    }

    public void showAll() {
        List<Reader> readers = repository.findAll();
        if (readers.isEmpty()) {
            System.out.println("No readers found.");
        } else {
            for (Reader reader : readers) {
                System.out.println("Reader: " + reader.getName());
            }
        }
    }
}
