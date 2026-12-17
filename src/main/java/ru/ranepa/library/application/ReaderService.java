package ru.ranepa.library.application;

import ru.ranepa.library.domain.Reader;
import java.util.List;

public class ReaderService {
    private final ReaderRepository readerRepo;

    public ReaderService(ReaderRepository readerRepo) {
        this.readerRepo = readerRepo;
    }

    public void addReader(Reader reader) {
        for (Reader r : readerRepo.findAll()) {
            if (r.getTicketNumber() == reader.getTicketNumber()) {
                throw new IllegalArgumentException("Читатель с таким номером билета уже существует!");
            }
        }
        readerRepo.add(reader);
    }

    public void showAllReaders() {
        List<Reader> readers = readerRepo.findAll();
        if (readers.isEmpty()) {
            System.out.println("Читатели не найдены.");
            return;
        }
        for (Reader reader : readers) {
            System.out.println(reader.getInfo());
        }
    }

    public Reader findByName(String name) {
        for (Reader reader : readerRepo.findAll()) {
            if (reader.getName().equalsIgnoreCase(name)) {
                return reader;
            }
        }
        System.out.println("Читатель с таким именем не найден.");
        return null;
    }
}

