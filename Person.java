public class Person {
    protected String name;
    protected String address;

    // Constructor
    public Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    // Method getInfo()
    public String getInfo() {
        return "Name: " + name + ", Address: " + address;
    }
}