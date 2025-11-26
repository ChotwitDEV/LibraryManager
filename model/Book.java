// Book.java
package model;
public class Book {
    private String id;
    private String title;
    private String author;
    private boolean borrowed;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.borrowed = false;
    }
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isBorrowed() { return borrowed; }
    public void setBorrowed(boolean b) { borrowed = b; }

    @Override //@Override = บอกคอมไพเลอร์ว่า "เมธอดนี้ตั้งใจ override เมธอดที่มาจาก superclass หรือ interface"
    public String toString() {
        return String.format("[%s] %s by %s %s", 
            id, title, author, (borrowed ? "(Borrowed)" : "(Empty)")
        );
    }
}

