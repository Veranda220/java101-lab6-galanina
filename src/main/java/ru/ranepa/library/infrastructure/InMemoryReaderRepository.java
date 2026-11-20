package ru.ranepa.library.infrastructure;

import ru.ranepa.library.application.port.ReaderRepository;
import ru.ranepa.library.domain.Reader;
import java.util.ArrayList;
import java.util.List;

public class InMemoryReaderRepository implements ReaderRepository {
    private List<Reader> readers = new ArrayList<>();

    @Override
    public void add(Reader reader) {
        readers.add(reader);
    }

    @Override
    public List<Reader> findAll() {
        return readers;
    }
}
