
package page1;

public class BankAccount {

    // ตัวแปร private
    private String accountName;
    private double balance;

    // Constructor กำหนดชื่อเจ้าของบัญชี
    public BankAccount(String accountName) {
        this.accountName = accountName;
        this.balance = 0;
    }

    // เมธอดฝากเงิน
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("ฝากเงิน: " + amount + " บาท");
        } else {
            System.out.println("จำนวนเงินฝากไม่ถูกต้อง");
        }
    }

    // เมธอดถอนเงิน
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("ถอนเงิน: " + amount + " บาท");
        } else {
            System.out.println("ยอดเงินไม่เพียงพอหรือจำนวนเงินไม่ถูกต้อง");
        }
    }

    // เมธอดดูยอดเงิน
    public double getBalance() {
        return balance;
    }

    // เมธอดแสดงข้อมูลบัญชี
    public void displayInfo() {
        System.out.println("เจ้าของบัญชี: " + accountName);
        System.out.println("ยอดเงินคงเหลือ: " + getBalance() + " บาท");
        System.out.println("----------------------");
    }
}
