class College {
    static String name = "GCU";

    static void display() {
        System.out.println("College Name: " + name);
    }
}

public class StaticDemo {
    public static void main(String[] args) {
        College.display();
    }
}
