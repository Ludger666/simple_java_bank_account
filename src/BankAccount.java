import java.util.Scanner;

public class BankAccount {


    public String owner = "";
    private int balance = 0;
    private int password = 1488;
    public static String bankName = "JavaBank";

    public boolean auth(int pin) {
        return pin == password;
    }

    public void deposit(int amount) {
        if (amount < 1) {
            System.out.println("Недопустимая сумма пополнения!");
            return;
        } else {
            balance += amount;
            System.out.println("Баланс успешно пополнен! " + "Текущий баланс: " + balance);
        }
    }

    public void withdraw(int amount) {
        if (amount > balance) {
            System.out.println("Недостаточно средств");
        }
        else if (amount < 1) {
            System.out.println("Недопустимая сумма снятия");
        }
        else {
            balance -= amount;
            System.out.println("Успешное снятие! Баланс: " + balance);
        }
    }

    public void showBalance() {
        System.out.println("Ваш баланс: " + balance);
    }

    public static void showBankName() {
        System.out.println("Вас обслуживает " + bankName);
    }
}
