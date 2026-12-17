
package page1;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BankAccount {

    private String bankName;
    private String accountNumber;
    private String accountName;
    private double balance;

    // รูปแบบวันที่และเวลา
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    // Constructor
    public BankAccount(String bankName, String accountNumber,
            String accountName) {

        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.balance = 0;
    }

    // Method แสดงวันที่และเวลาปัจจุบัน
    private String getDateTime() {
        return LocalDateTime.now().format(formatter);
    }

    // Method ฝากเงิน
    public void deposit(double amount) {

        System.out.println("\n========== รายการฝากเงิน ==========");

        if (amount <= 0) {
            System.out.println("จำนวนเงินฝากไม่ถูกต้อง");
            return;
        }

        balance += amount;

        System.out.println("ธนาคาร: " + bankName);
        System.out.println("เลขบัญชี: " + accountNumber);
        System.out.println("เจ้าของบัญชี: " + accountName);
        System.out.println("วันที่และเวลา: " + getDateTime());
        System.out.println("ประเภท: ฝากเงิน");
        System.out.println("จำนวนเงินฝาก: " + amount + " บาท");
        System.out.println("สถานะ: ฝากเงินสำเร็จ");
        System.out.println("ยอดเงินคงเหลือ: " + balance + " บาท");

        System.out.println("==================================");
    }

    // Method ถอนเงิน
    public void withdraw(double amount) {

        System.out.println("\n========== รายการถอนเงิน ==========");

        System.out.println("ธนาคาร: " + bankName);
        System.out.println("เลขบัญชี: " + accountNumber);
        System.out.println("เจ้าของบัญชี: " + accountName);
        System.out.println("วันที่และเวลา: " + getDateTime());
        System.out.println("ประเภท: ถอนเงิน");
        System.out.println("จำนวนเงินที่ต้องการถอน: " + amount + " บาท");

        if (amount <= 0) {

            System.out.println("สถานะ: ถอนเงินไม่สำเร็จ");
            System.out.println("เหตุผล: จำนวนเงินไม่ถูกต้อง");

        } else if (amount > balance) {

            System.out.println("สถานะ: ถอนเงินไม่สำเร็จ");
            System.out.println("เหตุผล: ยอดเงินไม่เพียงพอ");

        } else {

            balance -= amount;

            System.out.println("สถานะ: ถอนเงินสำเร็จ");
        }

        System.out.println("ยอดเงินคงเหลือ: " + balance + " บาท");

        System.out.println("==================================");
    }

    // Method แสดงข้อมูลบัญชี
    public void displayInfo() {

        System.out.println("\n========== ข้อมูลบัญชี ==========");

        System.out.println("ธนาคาร: " + bankName);
        System.out.println("เลขบัญชี: " + accountNumber);
        System.out.println("เจ้าของบัญชี: " + accountName);
        System.out.println("ยอดเงินคงเหลือ: " + balance + " บาท");

        System.out.println("================================");
    }
}
