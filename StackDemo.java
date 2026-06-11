import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {

        // Membuat objek Book
        Book book1 = new Book("Pemrograman Java", "Andi");
        Book book2 = new Book("Struktur Data", "Budi");
        Book book3 = new Book("Basis Data", "Siti");

        // Membuat Stack
        Stack<Book> books = new Stack<>();

        // Menambahkan data ke Stack (push)
        books.push(book1);
        books.push(book2);
        books.push(book3);

        System.out.println("Isi Stack:");
        for (Book b : books) {
            System.out.println(b);
        }

        // Melihat elemen teratas (peek)
        System.out.println("\nData teratas (peek):");
        System.out.println(books.peek());

        // Mengambil dan menghapus elemen teratas (pop)
        System.out.println("\nData yang dikeluarkan (pop):");
        System.out.println(books.pop());

        System.out.println("\nIsi Stack setelah pop:");
        for (Book b : books) {
            System.out.println(b);
        }
    }
}