public class Customer {
    public String id;
    public String name;

    public Customer(){

    }

    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public Customer(String name) {
        this.id = "";
        this.name = name;
    }
    @Override
    public String toString(){
        return "ID: " + this.id + " Name: " + this.name;
    }
}
