package ru.ranepa.library.application;

import ru.ranepa.library.domain.Reader;
import java.util.List;

public interface ReaderRepository {
    void add(Reader reader);
    List<Reader> findAll();
    Reader findByName(String name);
}
