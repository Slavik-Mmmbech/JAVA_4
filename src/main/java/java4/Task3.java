package java4;

public class Task3 {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация ООП принципов ===\n");

        // 1. Создание переменной родительского типа
        Deposit myDeposit = new StandardDeposit(100000, 0.05, 2, 4);
        System.out.println("Переменная родительского типа: " + myDeposit.toString());

        // 2. Создание массива родительского типа и размещение объектов наследников
        Deposit[] deposits = new Deposit[3];
        deposits[0] = new StandardDeposit(100000, 0.05, 2, 1);
        deposits[1] = new StandardDeposit(100000, 0.05, 2, 12);
        deposits[2] = new SpecialDeposit(100000, 0.05, 2, 5000);

        // 3. Обработка массива одним циклом с вызовом переопределённого полиморфного метода
        System.out.println("\n--- Результаты расчёта для массива вкладов ---");
        for (Deposit deposit : deposits) {
            // Полиморфизм: вызывается метод конкретного подкласса
            double result = deposit.calculateFinalAmount();
            System.out.printf("%s\n=> Итоговая сумма: %.2f руб.\n", deposit.toString(), result);
        }

        // 4. Демонстрация equals() и hashCode()
        System.out.println("\n--- Демонстрация equals() и hashCode() ---");
        Deposit depositA = new StandardDeposit(100000, 0.05, 2, 12);
        Deposit depositB = new StandardDeposit(100000, 0.05, 2, 12);
        Deposit depositC = new SpecialDeposit(100000, 0.05, 2, 5000);

        System.out.println("depositA.hashCode(): " + depositA.hashCode());
        System.out.println("depositB.hashCode(): " + depositB.hashCode());
        System.out.println("depositA.equals(depositB): " + depositA.equals(depositB)); // true
        System.out.println("depositA.equals(depositC): " + depositA.equals(depositC)); // false
    }
}

