package Lap3;

public class Student {
    // การเก็บข้อมูล fields
    private String name;
    private double score;

    // Constructor
    public Student(String name, double score) {
        this.name = name;
        this.score = score;
    }

    // Method 2 : DisplayInfo
    public String calculateGrade() {
        if (score >= 80)
            return "A";
        if (score >= 70)
            return "B";
        if (score >= 60)
            return "C";
        if (score >= 50)
            return "D";
        return "F";
    }

    public void displayInfo() {
        System.out.println("Name:" + name);
        System.out.println("Score:" + score);
        System.out.println("Grade:" + calculateGrade());
    }
}
