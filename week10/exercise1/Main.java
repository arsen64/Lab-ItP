import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int balance = 0;

        System.out.println("Menu:");
        for (Drinks drink : Drinks.values()) {
            System.out.println((drink.ordinal() + 1) + ". " + drink.getName() + " - $" + drink.getPrice());
        }

        while (true) {
            System.out.println("\nBalance: $" + balance);
            System.out.println("1 - insert banknote, 2 - buy drink, 0 - take money back");
            int choice = readInt();

            if (choice == 0) {
                giveChange(balance);
                return;
            } else if (choice == 1) {
                System.out.print("Banknote: ");
                int value = readInt();
                if (Money.find(value) == null) {
                    System.out.println("Error: there is no such banknote");
                } else {
                    balance += value;
                }
            } else if (choice == 2) {
                System.out.print("Drink number: ");
                int number = readInt();
                if (number < 1 || number > Drinks.values().length) {
                    System.out.println("Error: there is no such drink");
                    continue;
                }
                Drinks drink = Drinks.values()[number - 1];
                if (balance < drink.getPrice()) {
                    System.out.println("Error: not enough money");
                    continue;
                }
                System.out.println("Here is your " + drink.getName());
                giveChange(balance - drink.getPrice());
                return;
            } else {
                System.out.println("Error: wrong input");
            }
        }
    }

    // returns the change with banknotes, the rest less than $1 is lost
    static void giveChange(double change) {
        int amount = (int) change;
        Money[] banknotes = Money.values();
        System.out.print("Change:");
        for (int i = banknotes.length - 1; i >= 0; i--) {
            while (amount >= banknotes[i].getDenomination()) {
                System.out.print(" $" + banknotes[i].getDenomination());
                amount -= banknotes[i].getDenomination();
            }
        }
        System.out.println();
        double lost = change - (int) change;
        if (lost > 0.001) {
            System.out.printf("Sorry, $%.2f can not be returned%n", lost);
        }
    }

    // returns 0 if the input is over and -1 if it is not a number
    static int readInt() {
        if (!scanner.hasNext()) {
            return 0;
        }
        if (!scanner.hasNextInt()) {
            scanner.next();
            return -1;
        }
        return scanner.nextInt();
    }
}
