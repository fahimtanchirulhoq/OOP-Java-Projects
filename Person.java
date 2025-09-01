package Assignment;

public class Person {
    String name;
    String Address;
    String Phone_no;

    public Person(String name, String Address, String Phone_no) {
        this.name = name;
        this.Address = Address;
        this.Phone_no =Phone_no;
    }

    @Override
    public String toString() {
        return "<" + name + ">>" +
                "<" + Address + ">>" +
                "<" + Phone_no + ">";
    }
}
