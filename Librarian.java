import java.util.ArrayList;

public class Librarian extends Person {
    private String employeeId;
    private String position;
    private ArrayList<Book> bookCollection;

    // Constructor
    public Librarian(String name, String address, String employeeId, String position) {
        super(name, address);
        this.employeeId = employeeId;
        this.position = position;
        this.bookCollection = new ArrayList<>();
    }

    // Method menambah buku ke koleksi
    public void addBook(Book book) {
        bookCollection.add(book);
        System.out.println("Buku '" + book.getTitle() + "' berhasil ditambahkan ke koleksi.");
    }

    // Method menghapus buku dari koleksi
    public void removeBook(String bookId) {
        for (Book book : bookCollection) {
            if (book.getBookId().equals(bookId)) {
                bookCollection.remove(book);
                System.out.println("Buku '" + book.getTitle() + "' berhasil dihapus dari koleksi.");
                return;
            }
        }
        System.out.println("Buku dengan ID " + bookId + " tidak ditemukan.");
    }

    // Method menampilkan semua buku di koleksi
    public void showAllBooks() {
        if (bookCollection.isEmpty()) {
            System.out.println("Koleksi buku kosong.");
        } else {
            System.out.println("=== Daftar Seluruh Buku di Perpustakaan ===");
            for (Book book : bookCollection) {
                book.getInfo();
            }
        }
    }

    // Method mencari buku berdasarkan judul
    public Book searchBookByTitle(String title) {
        for (Book book : bookCollection) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    // Getter
    public String getEmployeeId() {
        return employeeId;
    }

    public String getPosition() {
        return position;
    }
}