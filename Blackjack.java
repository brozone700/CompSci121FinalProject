public class Blackjack extends Game {

    private Deck deck;
    private Hand playerHand;
    private Hand dealerHand;

    public Blackjack(Player player) {
        super(player);
    }

    @Override
    public void play() {
        if (!placeBet()) {
            return;
        }
        deck = new Deck();
        playerHand = new Hand();
        dealerHand = new Hand();

        dealInitialCards();
        if (!playerHand.isBlackjack() && !dealerHand.isBlackjack()) {
            playerTurn();
            if (!playerHand.isBust()) {
                dealerTurn();
            }
        }
        decideWinner();
    }

    private void dealInitialCards() {
        playerHand.addCard(deck.deal());
        Card upCard = deck.deal();
        dealerHand.addCard(upCard);
        playerHand.addCard(deck.deal());
        dealerHand.addCard(deck.deal());   // dealer's hidden card
        System.out.println("\nDealer shows: " + upCard);
    }

    private void playerTurn() {
        boolean keepGoing = true;
        while (keepGoing && playerHand.getTotal() < 21) {
            System.out.println("\nYour hand: " + playerHand);
            System.out.print("1) Hit  2) Stand: ");
            String choice = CheckingAccount.input.nextLine().trim();
            switch (choice) {
                case "1" -> {
                    Card card = deck.deal();
                    playerHand.addCard(card);
                    System.out.println("You drew: " + card);
                }
                case "2" -> keepGoing = false;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void dealerTurn() {
        System.out.println("\nDealer reveals: " + dealerHand);
        while (dealerHand.getTotal() < 17) {
            Card card = deck.deal();
            dealerHand.addCard(card);
            System.out.println("Dealer draws: " + card);
        }
    }

    private void decideWinner() {
        System.out.println("\nYour hand:   " + playerHand);
        System.out.println("Dealer hand: " + dealerHand + "\n");

        String bet = String.format("%.2f", currentBet);
        if (playerHand.isBust()) {
            System.out.println("Bust! You lose " + bet + " chips.");
            payout(0);
        } else if (playerHand.isBlackjack() && dealerHand.isBlackjack()) {
            System.out.println("Both have blackjack. Push, your bet is returned.");
            payout(1);
        } else if (playerHand.isBlackjack()) {
            System.out.println("Blackjack! You win " + String.format("%.2f", currentBet * 1.5) + " chips.");
            payout(2.5);
        } else if (dealerHand.isBlackjack()) {
            System.out.println("Dealer has blackjack. You lose " + bet + " chips.");
            payout(0);
        } else if (dealerHand.isBust()) {
            System.out.println("Dealer busts! You win " + bet + " chips.");
            payout(2);
        } else if (playerHand.getTotal() > dealerHand.getTotal()) {
            System.out.println("You win " + bet + " chips.");
            payout(2);
        } else if (playerHand.getTotal() < dealerHand.getTotal()) {
            System.out.println("Dealer wins. You lose " + bet + " chips.");
            payout(0);
        } else {
            System.out.println("Push, your bet is returned.");
            payout(1);
        }
        System.out.println("Chips: " + player.getChipsString());
    }
}
