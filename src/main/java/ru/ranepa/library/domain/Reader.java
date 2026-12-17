package ru.ranepa.library.domain;

public class Reader {
    private String name;
    private int ticketNumber;

    public Reader(String name, int ticketNumber) {
        this.name = name;
        this.ticketNumber = ticketNumber;
    }

    public String getName() {
        return name;
    }

    public int getTicketNumber() {
        return ticketNumber;
    }

    public String getInfo() {
        return "Читатель: " + name + ", билет: " + ticketNumber;
    }
}
