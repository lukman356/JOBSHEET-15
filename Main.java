import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {

        // Sorting data String
        ArrayList<String> daftarSiswa = new ArrayList<>();

        daftarSiswa.add("Zainab");
        daftarSiswa.add("Andi");
        daftarSiswa.add("Rara");

        Collections.sort(daftarSiswa);

        System.out.println("Daftar Siswa Setelah Diurutkan:");
        System.out.println(daftarSiswa);

        // Sorting object Customer berdasarkan name
        ArrayList<Customer> customers = new ArrayList<>();

        customers.add(new Customer("Budi"));
        customers.add(new Customer("Andi"));
        customers.add(new Customer("Citra"));
        customers.add(new Customer("Dewi"));

        customers.sort((c1, c2) -> c1.name.compareTo(c2.name));

        System.out.println("\nData Customer Setelah Diurutkan:");
        System.out.println(customers);
    }
}