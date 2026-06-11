import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {

        TreeSet<String> fruits = new TreeSet<>();

        fruits.add("Apel");
        fruits.add("Mangga");
        fruits.add("Jeruk");
        fruits.add("Pisang");
        fruits.add("Semangka");

        System.out.println("Data Buah:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // Nomor 5
        System.out.println("\nFirst: " + fruits.first());
        System.out.println("Last: " + fruits.last());

        fruits.remove("Jeruk");
        System.out.println("Setelah remove " + fruits);

        fruits.pollFirst();
        System.out.println("Setelah poll first " + fruits);

        fruits.pollLast();
        System.out.println("Setelah poll last " + fruits);
    }
}