package com.library.model;

import java.time.Year;

public abstract class LibraryItem implements Borrowable {
    public static final int MIN_YEAR = 1450;

    private int id;
    private String title;
    private int year;
    private boolean borrowed;
    private String borrowerName;

    public LibraryItem(int id, String title, int year) {
        this.id = id;
        setTitle(title);
        setYear(year);
        this.borrowed = false;
        this.borrowerName = "";
    }

    public static int getCurrentYear() {
        return Year.now().getValue();
    }

    public static boolean isValidYear(int year) {
        return year >= MIN_YEAR && year <= getCurrentYear();
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (!isValidYear(year)) {
            throw new IllegalArgumentException(
                    "Year must be between " + MIN_YEAR + " and " + getCurrentYear() + ".");
        }
        this.year = year;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public String getStatus() {
        if (borrowed) {
            return "Borrowed";
        }
        return "Available";
    }

    protected String getBorrowInfo() {
        if (borrowed) {
            return "Borrowed by " + borrowerName;
        }
        return "Available";
    }

    // Borrowable
    @Override
    public void borrow(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
        if (borrowed) {
            throw new IllegalStateException(title + " is already borrowed.");
        }
        this.borrowed = true;
        this.borrowerName = name.trim();
    }

    @Override
    public void returnItem() {
        this.borrowed = false;
        this.borrowerName = "";
    }

    @Override
    public boolean isBorrowed() {
        return borrowed;
    }

    public abstract String getDetails();

    @Override
    public String toString() {
        return "LibraryItem[id=" + id + ", title=" + title + ", year=" + year + "]";
    }
}