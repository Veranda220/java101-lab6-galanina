package ru.ranepa.library.application.port;

import ru.ranepa.library.domain.LibraryItem;
import ru.ranepa.library.domain.Reader;
import java.util.List;

public class LibraryService {
    private LibraryItemRepository itemRepo;
    private ReaderRepository readerRepo;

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
                throw new IllegalArgumentException("Reader with this ticket already exists!");
            }
        }
        readerRepo.add(reader);
    }

    public void showAllItems() {
        List<LibraryItem> items = itemRepo.findAll();
        if (items.isEmpty()) {
            System.out.println("The collection is empty.");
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
        if (!found) System.out.println("No available items in the collection.");
    }

    public void searchByTitleOrAuthor(String query) {
        boolean found = false;
        for (LibraryItem item : itemRepo.findAll()) {
            if (item.getTitle().toLowerCase().contains(query.toLowerCase())) {
                System.out.println(item.getInfo());
                found = true;
            }
        }
        if (!found) System.out.println("Nothing found.");
    }

    public void issueItem(int inventoryNumber, int ticketNumber) {
        Reader reader = null;
        for (Reader r : readerRepo.findAll()) {
            if (r.getTicketNumber() == ticketNumber) reader = r;
        }
        if (reader == null) { System.out.println("Reader not found."); return; }

        LibraryItem item = null;
        for (LibraryItem i : itemRepo.findAll()) {
            if (i.getInventoryNumber() == inventoryNumber) item = i;
        }
        if (item == null) { System.out.println("Item not found."); return; }

        if (item.isIssued()) {
            System.out.println("This item is already issued!");
        } else {
            item.setIssued(true);
            System.out.println("Issued to reader " + reader.getName());
        }
    }

    public void returnItem(int inventoryNumber) {
        LibraryItem item = null;
        for (LibraryItem i : itemRepo.findAll()) {
            if (i.getInventoryNumber() == inventoryNumber) item = i;
        }
        if (item != null && item.isIssued()) {
            item.setIssued(false);
            System.out.println("Return accepted.");
        } else {
            System.out.println("This item cannot be returned.");
        }
    }

    public void showStatistics() {
        int issued = 0;
        for (LibraryItem item : itemRepo.findAll()) {
            if (item.isIssued()) issued++;
        }
        System.out.println("Total items: " + itemRepo.findAll().size());
        System.out.println("Issued: " + issued);
        System.out.println("Readers: " + readerRepo.findAll().size());
        System.out.println("Total registered: " + LibraryItem.getTotalCount());
    }
}
