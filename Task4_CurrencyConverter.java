import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

    public class Task4_CurrencyConverter {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Predefined exchange rates relative to 1 USD
            Map<String, Double> rates = new HashMap<>();
            rates.put("USD", 1.0);
            rates.put("INR", 83.5);
            rates.put("EUR", 0.92);
            rates.put("GBP", 0.79);
            rates.put("JPY", 156.0);

            System.out.println("=== Currency Converter ===");
            System.out.println("Available currencies: " + rates.keySet());

            System.out.print("Enter base currency: ");
            String base = sc.next().toUpperCase();

            System.out.print("Enter target currency: ");
            String target = sc.next().toUpperCase();

            if (!rates.containsKey(base) || !rates.containsKey(target)) {
                System.out.println("Invalid currency code.");
                sc.close();
                return;
            }

            System.out.print("Enter amount to convert: ");
            double amount = sc.nextDouble();

            // Convert amount to USD first, then to target currency
            double amountInUSD = amount / rates.get(base);
            double converted = amountInUSD * rates.get(target);

            System.out.printf("%.2f %s = %.2f %s%n", amount, base, converted, target);

            sc.close();
        }
    }

