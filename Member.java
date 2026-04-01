import java.util.ArrayList;

public class Member extends Person {
    private String memberId;
    private String phone;
    private ArrayList<Book> borrowedBooks;

    // Constructor
    public Member(String name, String address, String memberId, String phone) {
        super(name, address);
        this.memberId = memberId;
        this.phone = phone;
        this.borrowedBooks = new ArrayList<>();
    }

    // Method meminjam buku
    public void borrowBook(Book book) {
        if (book.isAvailable()) {
            borrowedBooks.add(book);
            book.setAvailable(false);
            System.out.println("Buku '" + book.getTitle() + "' berhasil dipinjam.");
        } else {
            System.out.println("Buku '" + book.getTitle() + "' sedang tidak tersedia.");
        }
    }

    // Method mengembalikan buku
    public void returnBook(Book book) {
        if (borrowedBooks.contains(book)) {
            borrowedBooks.remove(book);
            book.setAvailable(true);
            System.out.println("Buku '" + book.getTitle() + "' berhasil dikembalikan.");
        } else {
            System.out.println("Buku '" + book.getTitle() + "' tidak ditemukan dalam daftar pinjaman.");
        }
    }

    // Method menampilkan daftar buku yang dipinjam
    public void showBorrowedBooks() {
        if (borrowedBooks.isEmpty()) {
            System.out.println("Tidak ada buku yang dipinjam.");
        } else {
            System.out.println("Buku yang dipinjam oleh " + name + ":");
            for (Book book : borrowedBooks) {
                System.out.println("  - " + book.getTitle());
            }
        }
    }

    // Getter
    public String getMemberId() {
        return memberId;
    }
}