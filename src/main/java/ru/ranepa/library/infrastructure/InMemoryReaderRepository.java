package ru.ranepa.library.infrastructure;

import ru.ranepa.library.application.ReaderRepository;
import ru.ranepa.library.domain.Reader;
import java.util.ArrayList;
import java.util.List;

public class InMemoryReaderRepository implements ReaderRepository {
    private final List<Reader> readers = new ArrayList<>();

    @Override
    public void add(Reader reader) {
        readers.add(reader);
    }

    @Override
    public List<Reader> findAll() {
        return readers;
    }

    @Override
    public Reader findByName(String name) {
        for (Reader reader : readers) {
            if (reader.getName().equalsIgnoreCase(name)) {
                return reader;
            }
        }
        return null;
    }
}
