import java.io.Serializable;

public class Player extends Customer implements Serializable {

    private double chips;
    private Loan loan = new Loan(0, 0.02);

    public Player(String userName, String PIN) {
        super(userName, PIN);
        chips = 0;
    }

    public Player(String userName, String PIN, double checkingBalance, double savingsBalance, double chips) {
        super(userName, PIN, checkingBalance, savingsBalance);
        this.chips = chips;
    }

    public static void main(String[] args) {
        Player player = new Player("Alice", "0000", 1000, 1000, 100);
        if (player.login()) {
            System.out.println("LETS GO GAMBLING");
            player.start();
        } else {
            System.out.println("Login Failed");
        }
    }

    @Override
    public String menu() {
        System.out.println("\nPlayer Menu\n");
        System.out.println("0) Exit\n1) Manage Checking Account\n2) Manage Savings Account\n3) Change PIN\n4) Buy chips\n5) Cash out chips\n6) Take a loan\n7) Repay loan\n8) Play Blackjack\n9) Play Slots");
        System.out.println("\nChips: " + getChipsString() + "   Loan owed: " + loan.getAmountOwedString());
        System.out.print("Please enter a number 0-9: ");
        return CheckingAccount.input.nextLine().trim();
    }

    @Override
    public void start() {
        boolean keepGoing = true;
        while (keepGoing) {
            String choice = menu();
            switch (choice) {
                case "0" -> keepGoing = false;
                case "1" -> {
                    System.out.println("Checking Account");
                    getChecking().start();
                }
                case "2" -> {
                    System.out.println("Savings Account");
                    getSavings().start();
                }
                case "3" -> changePIN();
                case "4" -> buyChips();
                case "5" -> cashOut();
                case "6" -> takeLoan();
                case "7" -> repayLoan();
                case "8" -> new Blackjack(this).start();
                case "9" -> new Slots(this).start();
                case "99" -> {
                    addChips(99999);
                    System.out.println("Cheat activated.");
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    public double getChips() {
        return chips;
    }

    public String getChipsString() {
        return String.format("%.2f", chips);
    }

    public void addChips(double amount) {
        chips += amount;
    }

    public boolean removeChips(double amount) {
        if (amount <= 0 || amount > chips) {
            return false;
        }
        chips -= amount;
        return true;
    }

    private double readAmount() {
        try {
            double value = Double.parseDouble(CheckingAccount.input.nextLine().trim());
            return Double.isFinite(value) ? value : 0;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public void buyChips() {
        System.out.println("Buying chips (1 chip = $1.00)");
        System.out.println("Checking balance: " + getChecking().getBalanceString());
        System.out.print("How many chips? ");
        double amount = readAmount();
        if (amount <= 0) {
            System.out.println("Amount must be more than 0.");
        } else if (amount > getChecking().getBalance()) {
            System.out.println("Insufficient funds. Your balance is " + getChecking().getBalanceString() + ".");
        } else {
            getChecking().setBalance(getChecking().getBalance() - amount);
            addChips(amount);
            System.out.println("You now have " + getChipsString() + " chips.");
        }
    }

    public void cashOut() {
        System.out.println("Cashing out chips (1 chip = $1.00)");
        System.out.println("Your chips: " + getChipsString());
        System.out.print("How many chips to cash out? ");
        double amount = readAmount();
        if (removeChips(amount)) {
            getChecking().setBalance(getChecking().getBalance() + amount);
            System.out.println("New checking balance: " + getChecking().getBalanceString());
        } else {
            System.out.println("Invalid amount. You have " + getChipsString() + " chips.");
        }
    }

    public void takeLoan() {
        System.out.println("Taking a loan (paid out in chips; interest is added by the casino)");
        System.out.println("Currently owed: " + loan.getAmountOwedString());
        System.out.print("How much to borrow? ");
        double amount = readAmount();
        if (amount <= 0) {
            System.out.println("Amount must be more than 0.");
        } else {
            loan.addToLoan(amount);
            addChips(amount);
            System.out.println("You now have " + getChipsString() + " chips and owe " + loan.getAmountOwedString() + ".");
        }
    }

    public void repayLoan() {
        System.out.println("Repaying loan (paid with chips)");
        if (loan.isPaidOff()) {
            System.out.println("You do not owe anything.");
            return;
        }
        System.out.println("Currently owed: " + loan.getAmountOwedString() + ", chips: " + getChipsString());
        System.out.print("How much to repay? ");
        double amount = readAmount();
        if (amount <= 0) {
            System.out.println("Amount must be more than 0.");
        } else if (amount > chips) {
            System.out.println("Not enough chips. You have " + getChipsString() + ".");
        } else {
            double paid = loan.makePayment(amount);
            removeChips(paid);
            System.out.println(String.format("Paid %.2f. ", paid) + (loan.isPaidOff()
                    ? "Your loan is paid off."
                    : "You still owe " + loan.getAmountOwedString() + "."));
        }
    }

    public Loan getLoan() {
        return loan;
    }

    @Override
    public String getReport() {
        return super.getReport() + ", Chips: " + getChipsString() + ", Loan: " + loan.getAmountOwedString();
    }
}
