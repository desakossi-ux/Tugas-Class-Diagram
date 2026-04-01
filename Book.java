public class Book {
    private String bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    // Constructor
    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true; // Buku tersedia secara default
    }

    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void getInfo() {
        System.out.println("Book ID: " + bookId + ", Title: " + title +
                ", Author: " + author + ", Available: " + isAvailable);
    }
}