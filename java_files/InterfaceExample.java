interface A {
    void show();
}

interface B {
    void display();
}

class Demo implements A, B {
    public void show() {
        System.out.println("Show from A");
    }

    public void display() {
        System.out.println("Display from B");
    }
}

public class InterfaceExample {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.show();
        obj.display();
    }
}
