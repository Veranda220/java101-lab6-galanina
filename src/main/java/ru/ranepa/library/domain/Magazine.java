package ru.ranepa.library.domain;

public class Magazine extends LibraryItem {
    private int issueNumber;
    private String month;

    public Magazine(String title, int inventoryNumber, int issueNumber, String month) {
        super(title, inventoryNumber);
        this.issueNumber = issueNumber;
        this.month = month;
    }

    @Override
    public String getInfo() {
        return "Magazine: " + getTitle() + ", Issue: " + issueNumber + ", Month: " + month +
                (isIssued() ? " (Issued)" : " (Available)");
    }
}
