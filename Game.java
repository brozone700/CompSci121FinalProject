public abstract class Game implements HasMenu {

    public Player player;
    public double currentBet;

    public Game(Player player) {
        this.player = player;
    }

    public boolean placeBet() {
        System.out.println("Chips: " + player.getChipsString());
        if (player.getChips() <= 0) {
            System.out.println("You have no chips. Buy some from the player menu first.");
            return false;
        }
        System.out.print("Bet amount: ");
        double bet;
        try {
            bet = Double.parseDouble(CheckingAccount.input.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
            return false;
        }
        if (!(bet > 0)) {
            System.out.println("Bet must be more than 0.");
            return false;
        }
        if (!player.removeChips(bet)) {
            System.out.println("Not enough chips. You have " + player.getChipsString() + ".");
            return false;
        }
        currentBet = bet;
        player.getLoan().applyInterest();
        System.out.println("Loan interest applied. You owe " + player.getLoan().getAmountOwedString() + ".");
        return true;
    }

    public void payout(double multiplier) {
        player.addChips(currentBet * multiplier);
    }

    @Override
    public String menu() {
        System.out.println("\n" + getClass().getSimpleName() + " Menu\n");
        System.out.println("0) Back\n1) Play a round");
        System.out.print("Please enter a number 0-1: ");
        return CheckingAccount.input.nextLine().trim();
    }

    @Override
    public void start() {
        boolean keepGoing = true;
        while (keepGoing) {
            String choice = menu();
            switch (choice) {
                case "0" -> keepGoing = false;
                case "1" -> play();
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    public abstract void play();
}
