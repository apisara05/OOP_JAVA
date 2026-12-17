package Lap3; //สร้างตัวแปรเป็น Private

public class StudentDemo {
    public static void main(String[] args) {
        Student student1 = new Student("Mew", 85);
        Student student2 = new Student("Alice", 60);

        student1.displayInfo();
        System.out.println("----------------");
        student2.displayInfo();
    }
}
