import java.util.ArrayList;

public class DemoArrayList {
    public static void main(String[] args) {

        ArrayList<Customer> customers = new ArrayList<>();

        Customer customer1 = new Customer("C001", "Andi");
        Customer customer2 = new Customer("C002", "Budi");

        customers.add(customer1);
        customers.add(customer2);

        System.out.println("Data Awal Customer");
        for (Customer c : customers) {
            System.out.println(c);
        }

        // Nomor 4 & 5
        Customer customer3 = new Customer("C003", "Siti");
        customers.add(customer3);

        System.out.println("\nSetelah menambah customer3");
        for (Customer c : customers) {
            System.out.println(c);
        }

        // Nomor 6 & 7
        Customer customer4 = new Customer("C004", "Rina");
        customers.add(1, customer4);

        System.out.println("\nSetelah insert customer4 pada index 1");
        for (Customer c : customers) {
            System.out.println(c);
        }

        // Nomor 8
        System.out.println("\nPosisi customer4 : "
                + customers.indexOf(customer4));

        // Nomor 9
        System.out.println("Data pada index 2 : "
                + customers.get(2));

        // Nomor 11
        ArrayList<Customer> newCustomers = new ArrayList<>();

        Customer customer5 = new Customer("C005", "Dewi");
        Customer customer6 = new Customer("C006", "Joko");

        newCustomers.add(customer5);
        newCustomers.add(customer6);

        customers.addAll(newCustomers);

        System.out.println("\nSetelah addAll()");
        for (Customer c : customers) {
            System.out.println(c);
        }

        // Nomor 12
        System.out.println("\nDebugging dengan toString()");
        System.out.println(customers);
    }
}