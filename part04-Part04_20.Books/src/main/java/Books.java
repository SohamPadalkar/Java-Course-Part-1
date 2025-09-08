/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Vilas
 */
public class Books {
    private String title;
    private int numberOfPages;
    private int publicationYear;
    
    public Books(String title, int pageNo, int publicationYr) {
        this.title = title;
        this.numberOfPages = pageNo;
        this.publicationYear = publicationYr;
    }
    
    public String getTitle(){
        return title;
    } 
    
    public int getPages() {
        return numberOfPages;
    }
    
    public int getYear() {
        return publicationYear;
    }
    
    public String toString() {
        return title + ", " + numberOfPages + " pages, " + publicationYear;
    }
}
