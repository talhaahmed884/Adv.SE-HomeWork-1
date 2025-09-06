package com.cpp.homeWork1.aggregation;

/**
 * A Textbook class to represent the Title, Author, and Publisher of the textbook.
 */
public class Textbook {
    private String title;
    private String author;
    private String publisher;

    /**
     * no-argument constructor of the Textbook class.
     */
    public Textbook() {
        this.title = "";
        this.author = "";
        this.publisher = "";
    }

    /**
     * constructor with all the arguments to initialize and assign values to the variables of the class.
     *
     * @param title, author, and publisher of a textbook.
     */
    public Textbook(String title, String author, String publisher) {
        this.title = title;
        this.author = author;
        this.publisher = publisher;
    }

    /**
     * getter method to return the title of a textbook.
     *
     * @return title of a textbook.
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * setter method to set the title of a textbook.
     *
     * @param title of a textbook.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * getter method to return the author of a textbook.
     *
     * @return author of a textbook.
     */
    public String getAuthor() {
        return this.author;
    }

    /**
     * setter method to set the author of a textbook.
     *
     * @param author of a textbook.
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * getter method to return the publisher of a textbook.
     *
     * @return publisher of a textbook.
     */
    public String getPublisher() {
        return this.publisher;
    }

    /**
     * setter method to set the publisher of a textbook.
     *
     * @param publisher of a textbook.
     */
    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
}
