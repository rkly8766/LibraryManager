package com.library.service;

import com.library.model.Book;
import com.library.model.LibraryItem;

import java.util.ArrayList;

public class Library {
    private ArrayList<LibraryItem> items = new ArrayList<>();
    private int nextId = 1;

    public int getNextId() {
        int id = nextId;
        nextId++;
        return id;
    }

    public void add(LibraryItem item) {
        items.add(item);
    }

    public boolean remove(int id) {
        LibraryItem item = findById(id);
        if (item == null) {
            return false;
        }
        items.remove(item);
        return true;
    }

    public boolean update(int id, String title, String author, int year, String genre) {
        LibraryItem item = findById(id);
        if (item == null || !(item instanceof Book)) {
            return false;
        }
        Book book = (Book) item;
        book.setTitle(title);
        book.setAuthor(author);
        book.setYear(year);
        book.setGenre(genre);
        return true;
    }

    public LibraryItem findById(int id) {
        for (LibraryItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public ArrayList<LibraryItem> getAll() {
        return new ArrayList<>(items);
    }

    // An empty keyword returns everything
    public ArrayList<LibraryItem> search(String keyword) {
        ArrayList<LibraryItem> results = new ArrayList<>();
        String key = keyword.trim().toLowerCase();
        for (LibraryItem item : items) {
            boolean match = item.getTitle().toLowerCase().contains(key);
            if (item instanceof Book) {
                Book book = (Book) item;
                if (book.getAuthor().toLowerCase().contains(key)) {
                    match = true;
                }
            }
            if (match) {
                results.add(item);
            }
        }
        return results;
    }
}