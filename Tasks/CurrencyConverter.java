import java.util.HashMap;
import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        // Mock exchange rates (base: INR)
        HashMap<String, Double> rates = new HashMap<>();
        rates.put("USD", 0.012);  // 1 INR = 0.012 USD
        rates.put("EUR", 0.011);  // 1 INR = 0.011 EUR
        rates.put("JPY", 1.75);   // 1 INR = 1.75 JPY
        rates.put("GBP", 0.0095); // 1 INR = 0.0095 GBP
        rates.put("INR", 1.0);    // base

        HashMap<String, String> symbols = new HashMap<>();
        symbols.put("USD", "$");
        symbols.put("EUR", "€");
        symbols.put("JPY", "¥");
        symbols.put("GBP", "£");
        symbols.put("INR", "₹");

        Scanner scanner = new Scanner(System.in);

        System.out.println(" Welcome to Currency Converter");

        System.out.print("Enter base currency (INR, USD, EUR, GBP, JPY): ");
        String base = scanner.next().toUpperCase();

        System.out.print("Enter target currency (INR, USD, EUR, GBP, JPY): ");
        String target = scanner.next().toUpperCase();

        if (!rates.containsKey(base) || !rates.containsKey(target)) {
            System.out.println("Invalid currency selection.");
                return;
        }

        System.out.print("Enter amount in " + base + ": ");
        double amount = scanner.nextDouble();

        // Convert from base to INR, then INR to target
        double amountInINR = amount / rates.get(base); // Convert to INR
        double converted = amountInINR * rates.get(target);

        System.out.printf(" %.2f %s = %s%.2f %s\n",
                amount, base,
                symbols.get(target), converted, target);

        scanner.close();
    }
}
