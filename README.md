# CompSci121FinalProject
## LETSGOGAMBLING
```mermaid
classDiagram
    class HasMenu["HasMenu (interface)"] {
        +menu() String
        +start() void
    }

    class CheckingAccount["CheckingAccount (ser)"] {
        -double balance
        +CheckingAccount()
        +CheckingAccount(balance)
        +main() void
        +menu() String
        +start() void
        +getBalance() double
        +getBalanceString() String
        +setBalance(balance) void
        +checkBalance() void
        -getDouble() double
        +makeDeposit() void
        +makeWithdrawal() void
    }

    class SavingsAccount {
        -double interestRate
        +main() void
        +calcInterest() void
        +setInterestRate(rate) void
        +getInterestRate() double
    }

    class User["User (abstract)"] {
        -String userName
        -String PIN
        +login() boolean
        +login(userName, PIN) boolean
        +setUserName(userName) void
        +getUserName() String
        +setPIN(PIN) void
        +getPIN() String
        +getReport() String
    }

    class Admin {
        +Admin()
        +menu() String
        +start() void
        +getReport() String
    }

    class Customer["Customer (ser)"] {
        -CheckingAccount checking
        -SavingsAccount savings
        +Customer()
        +Customer(userName, PIN)
        +Customer(userName, PIN, checkingBal, savingsBal)
        +main() void
        +getChecking() CheckingAccount
        +getSavings() SavingsAccount
        +menu() String
        +start() void
        +changePIN() void
        +getReport() String
    }

    class Player["Player (ser)"] {
        -double chips
        -Loan loan
        +Player(userName, PIN)
        +Player(userName, PIN, checkingBal, savingsBal, chips)
        +main() void
        +menu() String
        +start() void
        +getChips() double
        +getChipsString() String
        +addChips(amount) void
        +removeChips(amount) boolean
        +buyChips() void
        +cashOut() void
        +takeLoan() void
        +repayLoan() void
        +getLoan() Loan
        +getReport() String
    }

    class Loan["Loan (ser)"] {
        -double amountOwed
        -double interestRate
        +Loan(amount, interestRate)
        +getAmountOwed() double
        +getAmountOwedString() String
        +addToLoan(amount) void
        +applyInterest() void
        +makePayment(amount) double
        +isPaidOff() boolean
    }

    class Game["Game (abstract)"] {
        +Player player
        +double currentBet
        +Game(player)
        +placeBet() boolean
        +payout(multiplier) void
        +menu() String
        +start() void
        +play() void
    }

    class Blackjack["Blackjack"] {
        -Deck deck
        -Hand playerHand
        -Hand dealerHand
        +play() void
        -dealInitialCards() void
        -playerTurn() void
        -dealerTurn() void
        -decideWinner() void
    }

    class Slots["Slots"] {
        -String[] symbols
        -int[] reels
        +play() void
        -spin() void
        -calcMultiplier() double
    }

    class Card["Card"] {
        -Suit suit
        -Rank rank
        +getValue() int
        +toString() String
    }

    class Suit["Suit (enum)"] {
        HEARTS
        DIAMONDS
        CLUBS
        SPADES
    }

    class Rank["Rank (enum)"] {
        TWO to TEN
        JACK
        QUEEN
        KING
        ACE
    }

    class Deck["Deck"] {
        -ArrayList cards
        +Deck()
        +shuffle() void
        +deal() Card
        +cardsLeft() int
    }

    class Hand["Hand"] {
        -ArrayList cards
        +addCard(card) void
        +getTotal() int
        +isBust() boolean
        +isBlackjack() boolean
        +toString() String
    }

    class Casino["Casino"] {
        -String FILE_NAME
        -Admin admin
        -ArrayList customers
        +Casino()
        +main() void
        +loadSampleCustomers() void
        +loadCustomers() void
        +saveCustomers() void
        +fullCustomerReport() void
        +addUser() void
        +applyInterest() void
        +applyLoanInterest() void
        +loginAsPlayer() void
        +menu() String
        +start() void
        +startAdmin() void
    }

    HasMenu <|.. CheckingAccount : Implements
    HasMenu <|.. User : Implements
    HasMenu <|.. Game : Implements
    HasMenu <|.. Casino : Implements
    CheckingAccount <|-- SavingsAccount : Extends
    User <|-- Admin : Extends
    User <|-- Customer : Extends
    Customer <|-- Player : Extends
    Game <|-- Blackjack : Extends
    Game <|-- Slots : Extends

    Customer "1" o-- "1" CheckingAccount
    Customer "1" o-- "1" SavingsAccount
    Player "1" o-- "1" Loan
    Game "n" o-- "1" Player
    Blackjack "1" o-- "1" Deck
    Blackjack "1" o-- "2" Hand
    Deck "1" o-- "n" Card
    Hand "1" o-- "n" Card
    Card "n" o-- "1" Suit
    Card "n" o-- "1" Rank
    Casino "1" o-- "1" Admin
    Casino "1" o-- "n" Customer
```
