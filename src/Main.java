public class Main {

        public static void main(String[] args) {

            System.out.println("===== ABSTRACTION DEMO =====");

            Payment payment1 = new CardPayment("Ayesha");
            Payment payment2 = new MobilePayment("Rahim");

            try {
                payment1.showDetails();
                payment1.processPayment(1500);

                System.out.println();

                payment2.showDetails();
                payment2.processPayment(750);

                System.out.println();

                // Custom Exception
                payment1.processPayment(-500);

            } catch (PaymentException e) {
                System.out.println("Payment Error: "
                        + e.getMessage());

            } finally {
                System.out.println(
                        "Payment process completed."
                );
            }

            System.out.println();
            System.out.println("===== BUILT-IN EXCEPTIONS =====");

            // ArithmeticException
            try {
                int result = 10 / 0;
                System.out.println(result);

            } catch (ArithmeticException e) {
                System.out.println(
                        "Arithmetic Error: Cannot divide by zero."
                );
            }

            // NumberFormatException
            try {
                int number = Integer.parseInt("Hello");
                System.out.println(number);

            } catch (NumberFormatException e) {
                System.out.println(
                        "Number Error: Invalid number format."
                );
            }

            System.out.println();
            System.out.println("Program finished successfully.");
        }
    }


