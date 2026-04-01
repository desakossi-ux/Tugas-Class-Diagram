import java.util.Date;

public class Borrowing {
    private String borrowId;
    private Date borrowDate;
    private Date returnDate;
    private String status; // "BORROWED", "RETURNED"
    private Member member;
    private Book book;

    // Constructor
    public Borrowing(String borrowId, Member member, Book book) {
        this.borrowId = borrowId;
        this.member = member;
        this.book = book;
        this.borrowDate = new Date(); // tanggal saat ini
        this.status = "BORROWED";
    }

    // Method menghitung denda (jika lebih dari 7 hari)
    public double calculateFine() {
        if (returnDate == null) {
            return 0;
        }
        long diffMillis = returnDate.getTime() - borrowDate.getTime();
        long diffDays = diffMillis / (1000 * 60 * 60 * 24);

        if (diffDays > 7) {
            return (diffDays - 7) * 5000; // denda Rp 5000 per hari
        }
        return 0;
    }

    // Method menyetujui pengembalian buku
    public void approveReturn() {
        this.status = "RETURNED";
        this.returnDate = new Date();
        book.setAvailable(true);
        System.out.println("Pengembalian buku '" + book.getTitle() + "' telah disetujui.");

        double fine = calculateFine();
        if (fine > 0) {
            System.out.println("Denda keterlambatan: Rp " + fine);
        }
    }

    // Getters
    public String getBorrowId() {
        return borrowId;
    }

    public Date getBorrowDate() {
        return borrowDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public String getStatus() {
        return status;
    }

    public Member getMember() {
        return member;
    }

    public Book getBook() {
        return book;
    }

    // Method untuk menampilkan info peminjaman
    public void getInfo() {
        System.out.println("Borrow ID: " + borrowId);
        System.out.println("Member: " + member.getInfo());
        System.out.println("Book: " + book.getTitle());
        System.out.println("Borrow Date: " + borrowDate);
        System.out.println("Status: " + status);
        if (returnDate != null) {
            System.out.println("Return Date: " + returnDate);
        }
    }
}