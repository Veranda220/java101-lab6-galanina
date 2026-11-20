package ru.ranepa.library.domain;

public abstract  class LibraryItem {
        private String title;
        private int inventoryNumber;
        private boolean isIssued;
        private static int totalCount = 0;

        public LibraryItem(String title, int inventoryNumber) {
            this.title = title;
            this.inventoryNumber = inventoryNumber;
            this.isIssued = false;
            totalCount++;
        }

        public String getTitle() { return title; }
        public int getInventoryNumber() { return inventoryNumber; }
        public boolean isIssued() { return isIssued; }
        public void setIssued(boolean isIssued) { this.isIssued = isIssued; }
        public static int getTotalCount() { return totalCount; }

        public abstract String getInfo();{
    }
}

