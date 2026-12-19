public abstract class Payment {


        private String customerName;

        public Payment(String customerName) {
            this.customerName = customerName;
        }

        public String getCustomerName() {
            return customerName;
        }

        // Abstract method
        public abstract void processPayment(double amount)
                throws PaymentException;

        // Normal method
        public void showDetails() {
            System.out.println("Customer Name: " + customerName);
        }
    }





