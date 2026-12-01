public class Slots extends Game {

    private String[] symbols = {"CHERRY", "LEMON", "ORANGE", "BELL", "BAR", "SEVEN"};
    private int[] reels = new int[3];

    public Slots(Player player) {
        super(player);
    }

    @Override
    public void play() {
        if (!placeBet()) {
            return;
        }
        spin();
        System.out.println("\n[ " + symbols[reels[0]] + " | " + symbols[reels[1]] + " | " + symbols[reels[2]] + " ]\n");

        double multiplier = calcMultiplier();
        String bet = String.format("%.2f", currentBet);
        if (multiplier > 1) {
            System.out.println("Three of a kind! You win " + String.format("%.2f", currentBet * (multiplier - 1)) + " chips.");
        } else if (multiplier == 1) {
            System.out.println("A pair. Your bet is returned.");
        } else {
            System.out.println("No match. You lose " + bet + " chips.");
        }
        payout(multiplier);
        System.out.println("Chips: " + player.getChipsString());
    }

    private void spin() {
        for (int i = 0; i < reels.length; i++) {
            reels[i] = (int) (Math.random() * symbols.length);
        }
    }

    private double calcMultiplier() {
        if (reels[0] == reels[1] && reels[1] == reels[2]) {
            String symbol = symbols[reels[0]];
            if (symbol.equals("SEVEN")) {
                return 50;
            }
            if (symbol.equals("BAR")) {
                return 25;
            }
            return 10;
        }
        if (reels[0] == reels[1] || reels[1] == reels[2] || reels[0] == reels[2]) {
            return 1;
        }
        return 0;
    }
}
