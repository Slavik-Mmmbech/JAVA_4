package java4;

import java.util.Objects;

public class Deposit {
    // Поля сделаны private для инкапсуляции
    private double initialAmount; // P
    private double annualRate;    // r
    private double termInYears;   // t

    // Конструктор с валидацией
    public Deposit(double initialAmount, double annualRate, double termInYears) {
        if (initialAmount < 0) throw new IllegalArgumentException("Сумма не может быть отрицательной!");
        if (annualRate < 0) throw new IllegalArgumentException("Ставка не может быть отрицательной!");
        if (termInYears <= 0) throw new IllegalArgumentException("Срок должен быть строго больше 0!");

        this.initialAmount = initialAmount;
        this.annualRate = annualRate;
        this.termInYears = termInYears;
    }

    public double calculateFinalAmount() {
        return initialAmount * (1 + annualRate * termInYears);
    }

    public double getInitialAmount() { return initialAmount; }
    public double getAnnualRate() { return annualRate; }
    public double getTermInYears() { return termInYears; }

    @Override
    public String toString() {
        return String.format("Deposit{P=%.2f, r=%.4f, t=%.2f}", initialAmount, annualRate, termInYears);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Deposit deposit = (Deposit) o;
        return Double.compare(deposit.initialAmount, initialAmount) == 0 &&
                Double.compare(deposit.annualRate, annualRate) == 0 &&
                Double.compare(deposit.termInYears, termInYears) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(initialAmount, annualRate, termInYears);
    }
}

public class SpecialDeposit extends Deposit {
    private double monthlyTopUp; // Доп параметр

    public SpecialDeposit(double initialAmount, double annualRate, double termInYears, double monthlyTopUp) {
        super(initialAmount, annualRate, termInYears);
        if (monthlyTopUp < 0) {
            throw new IllegalArgumentException("Ежемесячное пополнение не может быть отрицательным!");
        }
        this.monthlyTopUp = monthlyTopUp;
    }

    public double getMonthlyTopUp() { return monthlyTopUp; }

    @Override
    public double calculateFinalAmount() {
        double P = getInitialAmount();
        double r = getAnnualRate();
        double t = getTermInYears();
        double n = 12; // Ежемесячное начисление

        // Формула сложного процента для начальной суммы + формула будущей стоимости аннуитета для пополнений
        double principalPart = P * Math.pow((1 + r / n), n * t);
        double topUpPart = monthlyTopUp * ((Math.pow(1 + r / n, n * t) - 1) / (r / n));

        return principalPart + topUpPart;
    }

    @Override
    public String toString() {
        return "SpecialDeposit{" +
                "monthlyTopUp=" + monthlyTopUp +
                ", base=" + super.toString() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        SpecialDeposit that = (SpecialDeposit) o;
        return Double.compare(that.monthlyTopUp, monthlyTopUp) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), monthlyTopUp);
    }
}

public class StandardDeposit extends Deposit {
    private int compoundingFrequency; // n (колво начислений в год)

    public StandardDeposit(double initialAmount, double annualRate, double termInYears, int compoundingFrequency) {
        super(initialAmount, annualRate, termInYears); // Вызов конструктора родителя
        if (compoundingFrequency <= 0) {
            throw new IllegalArgumentException("Количество начислений должно быть строго больше 0!");
        }
        this.compoundingFrequency = compoundingFrequency;
    }

    public int getCompoundingFrequency() { return compoundingFrequency; }

    // Переопределение метода (Overriding)
    @Override
    public double calculateFinalAmount() {
        double P = getInitialAmount();
        double r = getAnnualRate();
        double t = getTermInYears();
        double n = this.compoundingFrequency;
        return P * Math.pow((1 + r / n), n * t);
    }

    @Override
    public String toString() {
        return "StandardDeposit{" +
                "n=" + compoundingFrequency +
                ", base=" + super.toString() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        StandardDeposit that = (StandardDeposit) o;
        return compoundingFrequency == that.compoundingFrequency;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), compoundingFrequency);
    }
}

