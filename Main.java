import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CurrencyConverter converter =
                new CurrencyConverter();

        while (true) {

            System.out.println("\n===== Currency Converter =====");
            System.out.println("1. USD to INR");
            System.out.println("2. INR to USD");
            System.out.println("3. Exit");

            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter USD Amount: ");
                    double usd = sc.nextDouble();

                    if (usd <= 0) {
                        System.out.println("Invalid Amount!");
                        break;
                    }

                    double inr = converter.convertUsdToInr(usd);

                    System.out.println("Converted Amount = "
                            + inr + " INR");

                    break;

                case 2:

                    System.out.print("Enter INR Amount: ");
                    double rupees = sc.nextDouble();

                    if (rupees <= 0) {
                        System.out.println("Invalid Amount!");
                        break;
                    }

                    double dollars = converter.convertInrToUsd(rupees);

                    System.out.println("Converted Amount = "
                            + dollars + " USD");

                    break;

                case 3:

                    System.out.println("Thank you!");
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}