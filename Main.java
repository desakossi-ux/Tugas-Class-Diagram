public class Main {
    public static void main(String[] args) {
        // Buat buku-buku
        Book book1 = new Book("B001", "Pemrograman Java", "Woozi");
        Book book2 = new Book("B002", "Kalkulus Dasar", "Ari");
        Book book3 = new Book("B003", "Algoritma dan Struktur Data", "Praba");

        // Buat member
        Member member = new Member("Praba", "Jl. Mawar No. 1", "M001", "08123456789");

        // Tampilkan info member
        System.out.println(member.getInfo());
        System.out.println("Member ID: " + member.getMemberId());
        System.out.println();

        // Member meminjam buku
        member.borrowBook(book1);
        member.borrowBook(book2);
        member.borrowBook(book3);
        System.out.println();

        // Tampilkan buku yang dipinjam
        member.showBorrowedBooks();
        System.out.println();

        // Member mengembalikan buku
        member.returnBook(book1);
        System.out.println();

        // Tampilkan sisa buku yang dipinjam
        member.showBorrowedBooks();
    }
}