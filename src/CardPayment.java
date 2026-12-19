 class CardPayment extends Payment {

    public CardPayment(String customerName) {
        super(customerName);
    }

    @Override
    public void processPayment(double amount)
            throws PaymentException {

        if (amount <= 0) {
            throw new PaymentException(
                    "Payment amount must be greater than zero."
            );
        }

        System.out.println("Card payment successful.");
        System.out.println("Paid Amount: " + amount + " Taka");
    }
}

