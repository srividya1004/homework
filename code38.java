class Payment {
    void processPayment() {
        System.out.println("Processing payment");
    }
}

class UPI extends Payment {
    void processPayment() {
        System.out.println("UPI payment processed");
    }
}

class CreditCard extends Payment {
    void processPayment() {
        System.out.println("Credit card payment processed");
    }
}
class code38
{

    public static void main(String[] args) {
        Payment[] payments = { new UPI(), new CreditCard() };

        for (Payment p : payments) {
            p.processPayment();
        }
    }
}
