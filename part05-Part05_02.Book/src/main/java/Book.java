/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Vilas
 */
public class Book {
    
    private String authorName;
    private String title;
    private int numberOfPages;
    
    public Book(String author, String name, int pages) {
        this.authorName = author;
        this.title = name;
        this.numberOfPages = pages;
    }
    
    public String getAuthor() {
        return this.authorName;
    }
    
    public String getName() {
        return this.title;
    }
    
    public int getPages() {
        return this.numberOfPages;
    }
    
    public String toString() {
        return authorName + ", " + title + ", " + numberOfPages + " pages";
    }
}
