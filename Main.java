
import java.util.*;

class Stock {
    String name;
    String symbol;
    double price;

    Stock(String name, String symbol, double price) {
        this.name = name;
        this.symbol = symbol;
        this.price = price;
    }
}

class Transaction {
    String type, symbol;
    int quantity;
    double amount;

    Transaction(String type, String symbol, int quantity, double amount) {
        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.amount = amount;
    }
}

class Trader {
    double balance = 100000;
    HashMap<String, Integer> portfolio = new HashMap<>();
}

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Trader user = new Trader();
    static ArrayList<Stock> stocks = new ArrayList<>();
    static ArrayList<Transaction> history = new ArrayList<>();

    static Stock findStock(String symbol) {
        for (Stock s : stocks) {
            if (s.symbol.equalsIgnoreCase(symbol))
                return s;
        }
        return null;
    }

    static void displayStocks() {
        System.out.println("\n--- STOCK MARKET ---");
        for (Stock s : stocks) {
            System.out.println(s.symbol + " - " + s.name + " Rs." + s.price);
        }
    }

    static void buyStock() {
        displayStocks();
        System.out.print("Enter stock symbol: ");
        Stock s = findStock(sc.next());

        if (s == null) {
            System.out.println("Stock not found!");
            return;
        }

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        if (qty <= 0 || s.price * qty > user.balance) {
            System.out.println("Invalid quantity or insufficient balance!");
            return;
        }

        double cost = s.price * qty;
        user.balance -= cost;
        user.portfolio.put(s.symbol,
            user.portfolio.getOrDefault(s.symbol, 0) + qty);

        history.add(new Transaction("BUY", s.symbol, qty, cost));
        System.out.println("Stock purchased successfully!");
    }

    static void sellStock() {
        System.out.print("Enter stock symbol: ");
        Stock s = findStock(sc.next());

        if (s == null) {
            System.out.println("Stock not found!");
            return;
        }

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        int owned = user.portfolio.getOrDefault(s.symbol, 0);

        if (qty <= 0 || qty > owned) {
            System.out.println("You don't have enough shares!");
            return;
        }

        double amount = s.price * qty;
        user.balance += amount;
        user.portfolio.put(s.symbol, owned - qty);

        history.add(new Transaction("SELL", s.symbol, qty, amount));
        System.out.println("Stock sold successfully!");
    }

    static void showPortfolio() {
        System.out.println("\n--- MY PORTFOLIO ---");

        for (String symbol : user.portfolio.keySet()) {
            int qty = user.portfolio.get(symbol);
            if (qty > 0)
                System.out.println(symbol + " : " + qty + " shares");
        }

        System.out.println("Balance: Rs." + user.balance);
    }

    static void showHistory() {
        System.out.println("\n--- TRANSACTION HISTORY ---");
        for (Transaction t : history) {
            System.out.println(t.type + " " + t.quantity +
                " " + t.symbol + " Rs." + t.amount);
        }
    }

    public static void main(String[] args) {
        stocks.add(new Stock("Reliance", "RIL", 1200));
        stocks.add(new Stock("TCS", "TCS", 3500));
        stocks.add(new Stock("Infosys", "INFY", 1800));
        stocks.add(new Stock("HDFC Bank", "HDFC", 1600));

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. Display Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: displayStocks(); break;
                case 2: buyStock(); break;
                case 3: sellStock(); break;
                case 4: showPortfolio(); break;
                case 5: showHistory(); break;
                case 6: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }
}
