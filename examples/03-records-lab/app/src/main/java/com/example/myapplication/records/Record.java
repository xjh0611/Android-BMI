package com.example.myapplication.records;

public final class Record {
    public final long id;
    public final String owner;
    public final String day;
    public final String title;
    public final long amountCents;

    public Record(long id, String owner, String day, String title, long amountCents) {
        this.id = id;
        this.owner = owner;
        this.day = day;
        this.title = title;
        this.amountCents = amountCents;
    }
}
