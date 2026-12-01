Casino.class: Casino.java Admin.class Player.class Blackjack.class Slots.class HasMenu.class
	javac -g Casino.java

Admin.class: Admin.java User.class
	javac -g Admin.java

Player.class: Player.java Customer.class Loan.class
	javac -g Player.java

Loan.class: Loan.java
	javac -g Loan.java

Customer.class: Customer.java User.class CheckingAccount.class SavingsAccount.class
	javac -g Customer.java

User.class: User.java HasMenu.class
	javac -g User.java

CheckingAccount.class: CheckingAccount.java HasMenu.class
	javac -g CheckingAccount.java

SavingsAccount.class: SavingsAccount.java CheckingAccount.class
	javac -g SavingsAccount.java

HasMenu.class: HasMenu.java
	javac -g HasMenu.java

Game.class: Game.java Player.class HasMenu.class
	javac -g Game.java

Blackjack.class: Blackjack.java Game.class Deck.class Hand.class
	javac -g Blackjack.java

Slots.class: Slots.java Game.class
	javac -g Slots.java

Deck.class: Deck.java Card.class
	javac -g Deck.java

Hand.class: Hand.java Card.class
	javac -g Hand.java

Card.class: Card.java Suit.class Rank.class
	javac -g Card.java

Suit.class: Suit.java
	javac -g Suit.java

Rank.class: Rank.java
	javac -g Rank.java

testCasino: Casino.class
	java Casino

testAdmin: Admin.class
	java Admin

testCustomer: Customer.class
	java Customer

testPlayer: Player.class
	java Player

testChecking: CheckingAccount.class
	java CheckingAccount

testSavings: SavingsAccount.class
	java SavingsAccount

clean:
	rm -f *.class
