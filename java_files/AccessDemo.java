class Person {
    public String name = "Hannah";
    private int age = 21;
    protected String city = "Chennai";

    public void showAge() {
        System.out.println(age);
    }
}

public class AccessDemo {
    public static void main(String[] args) {
        Person p = new Person();
        System.out.println(p.name);
        p.showAge();
        System.out.println(p.city);
    }
}
