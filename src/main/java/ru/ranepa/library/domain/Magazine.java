package ru.ranepa.library.domain;

public class Magazine extends LibraryItem {
    private int issue;
    private String month;

    public Magazine(String title, int inventoryNumber, int issue, String month) {
        super(title, inventoryNumber);
        this.issue = issue;
        this.month = month;
    }

    public int getIssue() {
        return issue;
    }

    public String getMonth() {
        return month;
    }

    @Override
    public String getInfo() {
        String status = isIssued() ? "выдан" : "в наличии";
        return "Журнал: " + getTitle() + ", выпуск: " + issue + ", месяц: " + month +
                ", инв. номер: " + getInventoryNumber() + ", статус: " + status;
    }
}
