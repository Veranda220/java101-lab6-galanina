package ru.ranepa.library.infrastructure;

import ru.ranepa.library.application.port.ReaderRepository;
import ru.ranepa.library.domain.Reader;
import java.util.ArrayList;
import java.util.List;

public class InMemoryReaderRepository implements ReaderRepository {
    private List<Reader> readers = new ArrayList<>();

    public void add(Reader reader) {
        // TODO: добавить в список
    }

    public List<Reader> findAll() {
        // TODO: вернуть список
        return null;
    }
}
