package Week6;

public class Q1 {
    public static void main(String[] args) {
        Student2 s2 = new Student2();
        s2.info();
    }
}

class Student2 {
    Student s = new Student();
    public void info() {
        System.out.println("The name is: " + s.name +
                "The age is: " + s.age +
                "The phone number is: " + s.phone_no);
    }
}