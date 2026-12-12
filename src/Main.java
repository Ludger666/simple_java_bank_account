import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        Scanner scan = new Scanner(System.in);

        System.out.print("Введите имя владельца: ");
        bankAccount.owner = scan.nextLine();

        boolean authorised = false;
        int attempts = 0;
        int maxAttempts = 3;

        while (attempts < maxAttempts) {
            System.out.print("Введите ПИН-код: ");
            authorised = bankAccount.auth(scan.nextInt());
            scan.nextLine();

            if (authorised) {
                System.out.println("Доступ разрешен!");
                break;
            } else {
                attempts++;
                System.out.println("Неверный пароль! Осталось попыток " + (maxAttempts - attempts));
            }
        }

        if (!authorised) {
            System.out.println("Доступ заблокирован!");
            scan.close();
            System.exit(0);
        }

        while (true) {

            System.out.print("Выберите действие: ");
            String choice = scan.nextLine();

            if (choice.equals("Пополнить")) {
                System.out.print("Введите сумму пополнения: ");
                bankAccount.deposit(scan.nextInt());
                scan.nextLine();
            } else if (choice.equals("Снять")) {
                System.out.print("Введите сумму снятия: ");
                bankAccount.withdraw(scan.nextInt());
                scan.nextLine();
            } else if (choice.equals("Банк")) {
                BankAccount.showBankName();
            } else if (choice.equals("Баланс")) {
                bankAccount.showBalance();
            } else if (choice.equals("Пока")) {
                System.out.println("Всего доброго!");
                break;
            } else {
                System.out.println("Всего доброго!");
                break;
            }
        }
        scan.close();
    }
}
