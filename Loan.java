import java.io.Serializable;

public class Loan implements Serializable {

    private double amountOwed;
    private double interestRate;

    public Loan(double amount, double interestRate) {
        this.amountOwed = amount;
        this.interestRate = interestRate;
    }

    public double getAmountOwed() {
        return amountOwed;
    }

    public String getAmountOwedString() {
        return String.format("$%.2f", amountOwed);
    }

    public void addToLoan(double amount) {
        amountOwed += amount;
    }

    public void applyInterest() {
        amountOwed += amountOwed * interestRate;
    }

    public double makePayment(double amount) {
        if (amount <= 0) {
            return 0;
        }
        double paid = Math.min(amount, amountOwed);
        amountOwed -= paid;
        return paid;
    }

    public boolean isPaidOff() {
        return amountOwed < 0.005;
    }
}
