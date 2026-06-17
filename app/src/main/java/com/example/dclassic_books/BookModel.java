package com.example.dclassic_books;

public class BookModel {
    public final String title;
    public final String author;
    public final String genre;
    public final String synopsis;
    public final String coverFile;
    public final boolean isFiction;
    public final int year;

    public BookModel(String title, String author, String genre, String synopsis,
                     String coverFile, boolean isFiction, int year) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.synopsis = synopsis;
        this.coverFile = coverFile;
        this.isFiction = isFiction;
        this.year = year;
    }
}
