package ru.ranepa.library.application;

import ru.ranepa.library.domain.LibraryItem;
import ru.ranepa.library.domain.Reader;
import java.util.List;

public class LibraryService {
    private final LibraryItemRepository itemRepo;
    private final ReaderRepository readerRepo;

    public LibraryService(LibraryItemRepository itemRepo, ReaderRepository readerRepo) {
        this.itemRepo = itemRepo;
        this.readerRepo = readerRepo;
    }

    public void addItem(LibraryItem item) {
        itemRepo.add(item);
    }

    public void addReader(Reader reader) {
        for (Reader r : readerRepo.findAll()) {
            if (r.getTicketNumber() == reader.getTicketNumber()) {
                throw new IllegalArgumentException("Читатель с таким номером билета уже существует!");
            }
        }
        readerRepo.add(reader);
    }

    public void showAllItems() {
        List<LibraryItem> items = itemRepo.findAll();
        if (items.isEmpty()) {
            System.out.println("Фонд пуст.");
            return;
        }
        for (LibraryItem item : items) {
            System.out.println(item.getInfo());
        }
    }

    public void showAvailableItems() {
        boolean found = false;
        for (LibraryItem item : itemRepo.findAll()) {
            if (!item.isIssued()) {
                System.out.println(item.getInfo());
                found = true;
            }
        }
        if (!found) System.out.println("Нет доступных единиц фонда.");
    }

    public void searchByTitleOrAuthor(String query) {
        boolean found = false;
        for (LibraryItem item : itemRepo.findAll()) {
            if (item.getTitle().toLowerCase().contains(query.toLowerCase())) {
                System.out.println(item.getInfo());
                found = true;
            }
        }
        if (!found) System.out.println("Ничего не найдено.");
    }

    public void issueItem(int inventoryNumber, int ticketNumber) {
        Reader reader = null;
        for (Reader r : readerRepo.findAll()) {
            if (r.getTicketNumber() == ticketNumber) {
                reader = r;
            }
        }
        if (reader == null) {
            System.out.println("Читатель не найден.");
            return;
        }

        LibraryItem item = null;
        for (LibraryItem i : itemRepo.findAll()) {
            if (i.getInventoryNumber() == inventoryNumber) {
                item = i;
            }
        }
        if (item == null) {
            System.out.println("Единица фонда не найдена.");
            return;
        }

        if (item.isIssued()) {
            System.out.println("Эта единица фонда уже выдана!");
        } else {
            item.setIssued(true);
            System.out.println("Выдано читателю " + reader.getName());
        }
    }

    public void returnItem(int inventoryNumber) {
        LibraryItem item = null;
        for (LibraryItem i : itemRepo.findAll()) {
            if (i.getInventoryNumber() == inventoryNumber) {
                item = i;
            }
        }
        if (item != null && item.isIssued()) {
            item.setIssued(false);
            System.out.println("Возврат принят.");
        } else {
            System.out.println("Эту единицу фонда нельзя вернуть.");
        }
    }

    public void showStatistics() {
        int issued = 0;
        for (LibraryItem item : itemRepo.findAll()) {
            if (item.isIssued()) {
                issued++;
            }
        }
        System.out.println("Всего единиц фонда: " + itemRepo.findAll().size());
        System.out.println("Выдано: " + issued);
        System.out.println("Читателей: " + readerRepo.findAll().size());
        System.out.println("Всего зарегистрировано: " + LibraryItem.getTotalCount());
    }
}
