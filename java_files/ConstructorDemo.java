class StudentInfo {
    String name;
    int age;

    StudentInfo() {
        name = "Unknown";
        age = 18;
    }

    StudentInfo(String n, int a) {
        name = n;
        age = a;
    }

    void show() {
        System.out.println(name + " - " + age);
    }
}

public class ConstructorDemo {
    public static void main(String[] args) {
        StudentInfo s1 = new StudentInfo();
        StudentInfo s2 = new StudentInfo("Hannah", 21);

        s1.show();
        s2.show();
    }
}
