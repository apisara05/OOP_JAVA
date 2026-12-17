
package page1;

public class BankAccountDemo {

    public static void main(String[] args) {

        // ธนาคาร ABC Bank

        // ลูกค้าคนที่ 1
        BankAccount customer1 = new BankAccount(
                "ABC Bank",
                "123-456-7890",
                "Alice");

        customer1.deposit(5000);
        customer1.withdraw(1000);
        customer1.displayInfo();

        // ลูกค้าคนที่ 2
        BankAccount customer2 = new BankAccount(
                "ABC Bank",
                "123-456-7891",
                "Mew");

        customer2.deposit(3000);
        customer2.withdraw(500);
        customer2.displayInfo();

        // ลูกค้าคนที่ 3
        BankAccount customer3 = new BankAccount(
                "ABC Bank",
                "123-456-7892",
                "Apisara");

        customer3.deposit(10000);
        customer3.withdraw(2500);
        customer3.displayInfo();

    }
}
