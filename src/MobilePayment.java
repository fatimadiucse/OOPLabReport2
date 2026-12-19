class MobilePayment extends Payment {

    public MobilePayment(String customerName) {
        super(customerName);
    }

    @Override
    public void processPayment(double amount)
            throws PaymentException {

        if (amount <= 0) {
            throw new PaymentException(
                    "Invalid mobile payment amount."
            );
        }

        System.out.println("Mobile payment successful.");
        System.out.println("Paid Amount: " + amount + " Taka");
    }
}

