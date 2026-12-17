package ru.ranepa.library.domain;

public abstract class LibraryItem {
    private static int totalCount = 0;

    private String title;
    private int inventoryNumber;
    private boolean issued;

    public LibraryItem(String title, int inventoryNumber) {
        this.title = title;
        this.inventoryNumber = inventoryNumber;
        this.issued = false;
        totalCount++;
    }

    public String getTitle() {
        return title;
    }

    public int getInventoryNumber() {
        return inventoryNumber;
    }

    public boolean isIssued() {
        return issued;
    }

    public void setIssued(boolean issued) {
        this.issued = issued;
    }

    public static int getTotalCount() {
        return totalCount;
    }

    public abstract String getInfo();
}
