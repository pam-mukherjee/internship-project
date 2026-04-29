package com.example.library;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class Library {
    private final Map<Integer, Book> books = new ConcurrentHashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    public Book addBook(String title, String author, int year) {
        int id = idGenerator.getAndIncrement();
        Book b = new Book(id, title, author, year);
        books.put(id, b);
        return b;
    }

    // This list is sorted by id ascending.
    public List<Book> listBooks() {
        List<Book> list = new ArrayList<>(books.values());
        Collections.sort(list, (a, b) -> Integer.compare(a.getId(), b.getId()));
        return list;
    }

    public Book findById(int id) {
        return books.get(id);
    }

    public List<Book> findByTitle(String query) {
        String q = query.toLowerCase();
        List<Book> res = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(q)) res.add(b);
        }
        return res;
    }

    public boolean removeById(int id) {
        return books.remove(id) != null;
    }
}
