package com.Praktikum.data;

import java.util.ArrayList;
import java.util.Locale;

public class LibraryController {
    private ArrayList<Book> listBook = new ArrayList<>();

    public LibraryController() {
        initializeData();
    }

    private void initializeData() {
        listBook.add(new Book("Laskar Pelangi", "B011", "Andrea Hirata", 3));
        listBook.add(new Book("3762 MDPL", "B012", "Faris", 4));
        listBook.add(new Book("Pemrograman Java", "B013", "Budi", 5));
    }

    public Book searchBookById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }

        String lowerId = id.toLowerCase(Locale.ROOT);
        for (Book b : listBook) {
            if (b.getIdBook().toLowerCase(Locale.ROOT).equals(lowerId)) {
                return b;
            }
        }
        return null;
    }

    public boolean validateInput(String input) {
        return input != null && !input.trim().isEmpty();
    }
}