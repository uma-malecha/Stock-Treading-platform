import java.util.Scanner;

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String stockName = "TCS";
        double price = 3500;
        int balance = 100000;
        int shares = 0;

        while (true) {
            System.out.println("\n----- STOCK TRADING PLATFORM -----");
            System.out.println("Stock : " + stockName);
            System.out.println("Current Price : ₹" + price);
            System.out.println("Balance : ₹" + balance);
            System.out.println("Owned Shares : " + shares);

            System.out.println("\n1. Buy Shares");
            System.out.println("2. Sell Shares");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter number of shares to buy: ");
                int qty = sc.nextInt();

                double cost = qty * price;

                if (cost <= balance) {
                    balance -= cost;
                    shares += qty;
                    System.out.println("Shares Purchased Successfully!");
                } else {
                    System.out.println("Insufficient Balance!");
                }

            } else if (choice == 2) {
                System.out.print("Enter number of shares to sell: ");
                int qty = sc.nextInt();

                if (qty <= shares) {
                    shares -= qty;
                    balance += qty * price;
                    System.out.println("Shares Sold Successfully!");
                } else {
                    System.out.println("Not enough shares!");
                }

            } else if (choice == 3) {
                System.out.println("Thank You!");
                break;
            } else {
                System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}