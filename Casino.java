import java.io.*;
import java.util.ArrayList;

public class Casino implements HasMenu {

    private static final String FILE_NAME = "customers.dat";

    private Admin admin;
    private ArrayList<Customer> customers;

    public Casino() {
        admin = new Admin();
        customers = new ArrayList<>();

        this.loadCustomers();
        Runtime.getRuntime().addShutdownHook(new Thread(this::saveCustomers));
        this.start();
        this.saveCustomers();
    }

    public static void main(String[] args) {
        new Casino();
    }

    public void loadSampleCustomers() {
        customers.clear();
        customers.add(new Player("Alice", "0000", 1000, 1000, 100));
        customers.add(new Player("Bob", "1111", 0, 0, 0));
        customers.add(new Player("Cindy", "2222", 0, 0, 0));
    }

    @SuppressWarnings("unchecked")
    public void loadCustomers() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            loadSampleCustomers();
            return;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            customers = (ArrayList<Customer>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load customers: " + e.getMessage());
        }
    }

    public void saveCustomers() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(customers);
        } catch (IOException e) {
            System.out.println("Could not save customers: " + e.getMessage());
        }
    }

    public void fullCustomerReport() {
        System.out.println("Full customer report");
        for (Customer c : customers) {
            System.out.println(c.getReport());
        }
    }

    public void addUser() {
        System.out.println("Add User");
        System.out.print("Name: ");
        String name = CheckingAccount.input.nextLine().trim();
        System.out.print("PIN: ");
        String pin = CheckingAccount.input.nextLine().trim();
        customers.add(new Player(name, pin));
    }

    public void applyInterest() {
        System.out.println("Apply interest");
        for (Customer c : customers) {
            c.getSavings().calcInterest();
            System.out.println("New balance: " + c.getSavings().getBalanceString());
        }
    }

    public void applyLoanInterest() {
        System.out.println("Apply loan interest");
        for (Customer c : customers) {
            if (c instanceof Player p) {
                p.getLoan().applyInterest();
                System.out.println(p.getUserName() + " now owes: " + p.getLoan().getAmountOwedString());
            }
        }
    }

    public void loginAsPlayer() {
        System.out.println("Player login");
        System.out.print("User name: ");
        String name = CheckingAccount.input.nextLine().trim();
        System.out.print("PIN: ");
        String pin = CheckingAccount.input.nextLine().trim();

        Customer currentPlayer = null;
        for (Customer c : customers) {
            if (c.login(name, pin)) {
                currentPlayer = c;
                break;
            }
        }

        if (currentPlayer != null) {
            System.out.println("Login Successful");
            currentPlayer.start();
            saveCustomers();
        } else {
            System.out.println("Login failed.");
        }
    }

    @Override
    public String menu() {
        System.out.println("\nCasino Menu\n");
        System.out.println("0) Exit system\n1) Login as admin\n2) Login as player\n");
        System.out.print("Action: ");
        return CheckingAccount.input.nextLine().trim();
    }

    @Override
    public void start() {
        boolean KeepGoing = true;
        while (KeepGoing) {
            String choice = menu();
            switch (choice) {
                case "0" -> KeepGoing = false;
                case "1" -> {
                    System.out.println("\nAdmin login\n");
                    if (admin.login()) {
                        startAdmin();
                    } else {
                        System.out.println("Login failed.");
                    }
                }
                case "2" -> loginAsPlayer();
                default -> System.out.println("Invalid choice.");
            }
            saveCustomers();
        }
    }

    public void startAdmin() {
        boolean KeepGoing = true;
        while (KeepGoing) {
            String choice = admin.menu();
            switch (choice) {
                case "0" -> KeepGoing = false;
                case "1" -> fullCustomerReport();
                case "2" -> addUser();
                case "3" -> applyInterest();
                case "4" -> applyLoanInterest();
                default -> System.out.println("Invalid choice.");
            }
            saveCustomers();
        }
    }
}
