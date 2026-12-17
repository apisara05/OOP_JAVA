public class StudentDemo {
    public static void main(String[] args) {
        // Object1
        Student student = new Student();// การสร้าง Object ใหม่
        student.name = "Alice";
        student.score = 80;

        String grade = student.calculateGrade();
        System.out.println(student.name + ":" + grade);

        // Object2
        Student student1 = new Student();// การสร้าง Object ใหม่
        student1.name = "Mew";// คำว่า Mew คือค่าของ state
        student1.score = 75;

        String grade1 = student1.calculateGrade();
        System.out.println(student1.name + ":" + grade1);
    }
}
