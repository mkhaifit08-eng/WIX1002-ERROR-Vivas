/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package viva3;

/**
 *
 * @author HP
 */

class RapidCard {
    public static final double MAX_BALANCE = 200.00;
    private static int totalCards = 0;
    private String cardId, ownerName;
    private double balance;

    public static int getTotalCards() {
        return totalCards;
    }

    public static double calculateFare(int stations) {
        if (stations < 1)
            return 0.00;
        else
            return 1.20 + (stations - 1) * 0.30;
    }

    RapidCard(String ownerName) {
        this.ownerName = ownerName;
        totalCards++;
        cardId = String.format("RC%03d", totalCards);
        balance = 0;
    }

    public String getCardId() {
        return cardId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void topUp(double amount) {
        if (amount > 0) {
            double total = balance + amount;
            if (total <= MAX_BALANCE) {
                balance = total;
                System.out.printf("%s: Topped up RM%.2f. Balance: RM%.2f%n", cardId, amount, balance);
            } else {
                System.out.printf("%s: Top-up rejected. Balance cannot exceed RM200.00.%n", cardId);
            }
        } else {
            System.out.printf("%s: Top-up amount must be positive.%n", cardId);
        }
    }

    public void tapRide(int stations) {
        if (stations > 0) {
            double fare = calculateFare(stations);
            if (balance >= fare) {
                balance -= fare;
                System.out.printf("%s: %d station(s), fare RM%.2f. Balance: RM%.2f%n", cardId, stations, fare, balance);
            } else {
                System.out.printf("%s: Gate closed! Fare RM%.2f, balance only RM%.2f.%n", cardId, fare, balance);
            }
        } else {
            System.out.printf("%s: Invalid number of stations.%n", cardId);
        }
    }

    public String toString() {
        return String.format("%s (%s) - Balance: RM%.2f", cardId, ownerName, balance);
    }

}

public class RapidCardTest {
    public static void main(String[] args) {
        System.out.println("Cards issued so far: " + RapidCard.getTotalCards());
        System.out.printf("Maximum balance allowed: RM%.2f%n",
                RapidCard.MAX_BALANCE);
        System.out.println("\n=== Fare table (static method, no card needed) ===");
        for (int s = 1; s <= 5; s++) {
            System.out.printf("%d station(s): RM%.2f%n", s, RapidCard.calculateFare(s));
        }
        System.out.println("\n=== Issuing cards at KL Sentral ===");
        RapidCard aina = new RapidCard("Aina");
        RapidCard ravi = new RapidCard("Ravi");
        RapidCard meiLing = new RapidCard("Mei Ling");
        System.out.println("Cards issued so far: " + RapidCard.getTotalCards());
        System.out.println("\n=== Top-up ===");
        aina.topUp(20.00);
        ravi.topUp(5.00);
        meiLing.topUp(250.00);
        meiLing.topUp(-3.00);
        meiLing.topUp(10.00);
        System.out.println("\n=== Riding the LRT ===");
        aina.tapRide(8);
        ravi.tapRide(4);
        ravi.tapRide(10);
        meiLing.tapRide(0);
        meiLing.tapRide(3);
        System.out.println("\n=== End of day summary ===");
        System.out.println(aina);
        System.out.println(ravi);
        System.out.println(meiLing);
        System.out.println("Total cards issued: " + RapidCard.getTotalCards());
    }
}
