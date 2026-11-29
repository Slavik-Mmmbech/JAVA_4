package java4;

public class Task1 {
    public static void main(String[] args) {
        System.out.println("--- Создание и успешные операции ---");

        BankAccount account1 = new BankAccount("Анна Иванова", 1000.0);
        System.out.println(account1.getAccountInfo());

        account1.deposit(500.0);
        System.out.println("После внесения 5000 рублей" + account1.getAccountInfo());
        account1.withdraw(200.0);
        System.out.println("После снятия 200 рублей: " + account1.getAccountInfo());

        System.out.println("\n--- Исключения ---");

        BankAccount account2 = new BankAccount("Петр Сидоров", 500.0);

        // Отсутствие владельца аккаунта
        try {
            BankAccount account3 = new BankAccount("", 100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка создания: " + e.getMessage());
        }

        // Отрицательное значение пополнения
        try {
            account2.deposit(-50.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка пополнения: " + e.getMessage());
        }

        // Недостаточно средств
        try {
            account2.withdraw(1000.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка снятия: " + e.getMessage());
        }

        // Снятие отрицательной/нулевой суммы
        try {
            account2.withdraw(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка снятия (ноль): " + e.getMessage());
        }

        System.out.println("\n--- Итоговое состояние account2 ---");
        System.out.println(account2.getAccountInfo());
    }
}

