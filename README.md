📚 Object-Oriented Programming (OOP) with Java

ยินดีต้อนรับสู่โปรเจกต์ OOP JAVA

Repository นี้จัดทำขึ้นเพื่อรวบรวมความรู้และฝึกฝนการเขียนโปรแกรมด้วยภาษา Java โดยเน้นการเรียนรู้แนวคิด Object-Oriented Programming (OOP) ตั้งแต่พื้นฐาน เหมาะสำหรับผู้ที่ไม่เคยเขียนโปรแกรมมาก่อน หรือผู้ที่ต้องการทบทวนความรู้เกี่ยวกับภาษา Java

📌 1. Java คืออะไร?

Java คือภาษาโปรแกรมคอมพิวเตอร์ที่ใช้สำหรับสั่งให้คอมพิวเตอร์ทำงานตามที่เราต้องการ

ตัวอย่างสิ่งที่สามารถสร้างด้วย Java ได้แก่

โปรแกรมคำนวณตัวเลข
โปรแกรมจัดการข้อมูลนักเรียน
โปรแกรมจัดการสินค้า
โปรแกรมระบบธนาคาร
โปรแกรมจัดการร้านค้า
แอปพลิเคชันและระบบต่าง ๆ

Java เป็นภาษาที่ได้รับความนิยม เพราะสามารถนำไปพัฒนาโปรแกรมได้หลากหลายรูปแบบ และมีแนวคิดการเขียนโปรแกรมที่เป็นระบบ

📌 2. OOP คืออะไร?

OOP ย่อมาจาก Object-Oriented Programming หรือการเขียนโปรแกรมเชิงวัตถุ

เป็นแนวคิดการเขียนโปรแกรมที่มองสิ่งต่าง ๆ ในชีวิตประจำวันให้กลายเป็นวัตถุ (Object) ในโปรแกรม

ตัวอย่างเช่น เรามีรถยนต์หนึ่งคัน

รถยนต์มีข้อมูลต่าง ๆ เช่น

ยี่ห้อ (Brand)
สี (Color)
รุ่น (Model)
ความเร็ว (Speed)

และรถยนต์สามารถทำสิ่งต่าง ๆ ได้ เช่น

สตาร์ทรถ (Start)
หยุดรถ (Stop)
เร่งความเร็ว (Accelerate)

ใน OOP เราสามารถนำข้อมูลและความสามารถเหล่านี้มารวมกันเป็น Object ได้

ทำไมต้องเรียน OOP?
ช่วยให้เขียนโปรแกรมเป็นระบบ
ทำให้โค้ดสามารถนำกลับมาใช้ใหม่ได้
ช่วยลดการเขียนโค้ดซ้ำ
ทำให้แก้ไขและดูแลโปรแกรมได้ง่ายขึ้น
เหมาะกับการพัฒนาโปรแกรมที่มีขนาดใหญ่
📌 3. พื้นฐานสำคัญก่อนเรียน OOP
3.1 Variable (ตัวแปร)

ตัวแปรคือพื้นที่สำหรับเก็บข้อมูลในโปรแกรม

ตัวอย่าง:

java
String name = "Somchai";
int age = 20;
double score = 85.5;

ความหมาย:

String ใช้เก็บข้อความ
int ใช้เก็บจำนวนเต็ม
double ใช้เก็บตัวเลขทศนิยม
3.2 Data Types (ชนิดข้อมูล)

ชนิดข้อมูลเป็นตัวกำหนดว่าตัวแปรจะเก็บข้อมูลประเภทใด

Data Type ความหมาย ตัวอย่าง
int จำนวนเต็ม 10
double ทศนิยม 10.5
char ตัวอักษร 'A'
String ข้อความ "Hello"
boolean จริงหรือเท็จ true
3.3 Operator (ตัวดำเนินการ)

ใช้สำหรับคำนวณหรือเปรียบเทียบข้อมูล

java
int a = 10;
int b = 5;

System.out.println(a + b); // 15
System.out.println(a - b); // 5
System.out.println(a * b); // 50
System.out.println(a / b); // 2

3.4 Condition (เงื่อนไข)

ใช้ตรวจสอบเงื่อนไขเพื่อให้โปรแกรมเลือกทำงาน

java
int age = 18;

if (age >= 18) {
    System.out.println("Adult");
} else {
    System.out.println("Not Adult");
}

3.5 Loop (การทำซ้ำ)

ใช้สั่งให้โปรแกรมทำงานซ้ำหลายครั้ง

java
for (int i = 1; i <= 5; i++) {
    System.out.println(i);
}

ผลลัพธ์คือเลข 1 ถึง 5

📌 4. หัวใจสำคัญของ OOP

OOP มีหลักการสำคัญ 4 ประการ เรียกว่า Four Pillars of OOP

4.1 Encapsulation (การห่อหุ้มข้อมูล)

เป็นการซ่อนข้อมูลภายใน Class และกำหนดวิธีการเข้าถึงข้อมูลอย่างเหมาะสม

ตัวอย่าง:

java
public class Student {
    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

อธิบาย:

private ใช้ป้องกันไม่ให้เข้าถึงตัวแปรจากภายนอกโดยตรง
setName() ใช้กำหนดชื่อ
getName() ใช้เรียกดูชื่อ
4.2 Inheritance (การสืบทอดคุณสมบัติ)

เป็นการนำคุณสมบัติและความสามารถจาก Class หนึ่งไปใช้ในอีก Class หนึ่ง

ตัวอย่าง:

java
class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

อธิบาย:

Animal เป็น Parent Class
Dog เป็น Child Class
Dog สามารถใช้ method eat() ที่สืบทอดมาจาก Animal ได้
4.3 Polymorphism (การพ้องรูป)

เป็นแนวคิดที่ทำให้สิ่งเดียวกันสามารถแสดงพฤติกรรมได้หลายรูปแบบ

ตัวอย่าง:

java
class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

อธิบาย:

Dog มีเสียงเห่า
Cat มีเสียงร้องเหมียว
ทั้งสอง Class ใช้ method ชื่อ sound() เหมือนกัน แต่ทำงานต่างกัน
4.4 Abstraction (การนามธรรม)

เป็นการซ่อนรายละเอียดการทำงานที่ซับซ้อน และแสดงเฉพาะส่วนสำคัญที่ผู้ใช้งานจำเป็นต้องรู้

ตัวอย่าง:

java
abstract class Animal {
    abstract void sound();
}

class Dog extends Animal {
    void sound() {
        System.out.println("Bark");
    }
}

อธิบาย:

abstract class เป็น Class ที่ใช้เป็นต้นแบบ
abstract method เป็น Method ที่กำหนดไว้แต่ยังไม่มีรายละเอียดการทำงาน
Class ลูกจะต้องกำหนดรายละเอียดการทำงานของ Method ที่สืบทอดมา
📌 5. Class และ Object คืออะไร?
Class

Class คือแม่แบบหรือพิมพ์เขียวที่ใช้กำหนดว่าต้องการให้ Object มีข้อมูลและความสามารถอะไรบ้าง

ตัวอย่าง:

java
class Student {
    String name;
    int age;

    void introduce() {
        System.out.println("My name is " + name);
    }
}

Object

Object คือสิ่งที่ถูกสร้างขึ้นมาจาก Class

ตัวอย่าง:

java
public class Main {
    public static void main(String[] args) {

        Student student1 = new Student();

        student1.name = "Somchai";
        student1.age = 20;

        student1.introduce();
    }
}

ผลลัพธ์:

text
My name is Somchai

สรุปง่าย ๆ:

Class = แม่แบบ
Object = สิ่งที่สร้างจากแม่แบบ
📌 6. Constructor คืออะไร?

Constructor คือ Method พิเศษที่ทำงานโดยอัตโนมัติเมื่อมีการสร้าง Object ใหม่

ตัวอย่าง:

java
class Student {
    String name;

    Student(String studentName) {
        name = studentName;
    }
}

การเรียกใช้งาน:

java
Student student1 = new Student("Somchai");

เมื่อสร้าง Object ชื่อ Somchai แล้ว Constructor จะกำหนดชื่อให้โดยอัตโนมัติ

📌 7. Method คืออะไร?

Method คือชุดคำสั่งที่ใช้กำหนดความสามารถหรือการทำงานของ Object

ตัวอย่าง:

java
public class Calculator {

    int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Calculator cal = new Calculator();

        int result = cal.add(10, 20);

        System.out.println(result);
    }
}

ผลลัพธ์:

text
30

📌 8. Access Modifiers

Access Modifiers คือคำสั่งที่ใช้กำหนดระดับการเข้าถึง Class, Variable และ Method

Modifier ความหมาย
public เข้าถึงได้จากทุกที่
private เข้าถึงได้ภายใน Class เดียวกัน
protected เข้าถึงได้ภายใน Package และ Class ลูกตามกฎของ Java
default เข้าถึงได้ภายใน Package เดียวกัน
📌 9. ตัวอย่างการนำ OOP ไปใช้จริง

ตัวอย่างระบบจัดการข้อมูลนักเรียน (Student Management System)

ระบบสามารถเก็บข้อมูลนักเรียน เช่น

รหัสนักเรียน
ชื่อนักเรียน
อายุ
คะแนน

และสามารถทำงานได้ เช่น

เพิ่มข้อมูลนักเรียน
แสดงข้อมูลนักเรียน
คำนวณคะแนน
แสดงผลการเรียน

ตัวอย่างโค้ด:

java
class Student {
    String name;
    int score;

    Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    void showInfo() {
        System.out.println("Name: " + name);
        System.out.println("Score: " + score);
    }
}

public class Main {
    public static void main(String[] args) {

        Student student = new Student("Somchai", 85);

        student.showInfo();
    }
}

ผลลัพธ์:

text
Name: Somchai
Score: 85

📌 10. สิ่งที่คาดว่าจะได้รับจากการเรียนรู้

เมื่อศึกษาเนื้อหาใน Repository นี้แล้ว ผู้เรียนจะสามารถ:

เข้าใจพื้นฐานการเขียนโปรแกรมภาษา Java
รู้จักตัวแปรและชนิดข้อมูล
เข้าใจการทำงานของ Class และ Object
สามารถสร้าง Constructor และ Method ได้
เข้าใจหลักการ OOP ทั้ง 4 ประการ
สามารถเขียนโปรแกรมโดยใช้แนวคิด OOP เบื้องต้นได้
สามารถนำความรู้ไปต่อยอดสร้างโปรแกรมจริงได้
📌 11. สรุป

Object-Oriented Programming เป็นแนวคิดสำคัญในการพัฒนาซอฟต์แวร์ โดยช่วยให้การเขียนโปรแกรมมีโครงสร้างที่ชัดเจน เป็นระเบียบ และสามารถนำกลับมาใช้ใหม่ได้

การเรียนรู้ OOP ควรเริ่มจากพื้นฐาน Java ทำความเข้าใจ Class และ Object ก่อน จากนั้นจึงศึกษา Encapsulation, Inheritance, Polymorphism และ Abstraction ตามลำดับ

การฝึกเขียนโค้ดด้วยตนเองอย่างสม่ำเสมอ จะช่วยให้เข้าใจแนวคิด OOP ได้ดียิ่งขึ้น

Language: Java

Topic: Object-Oriented Programming (OOP)

Repository: OOP_JAVA

Author: ApIsara
