class Student {
    String name = "Hannah";
    int age = 21;

    void display() {
        System.out.println(name);
        System.out.println(age);
    }
}

public class ClassDemo {
    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
}
