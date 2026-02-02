interface OnlinePayment {
    void processPayment();
}

class Paytm implements OnlinePayment {
    public void processPayment() {
        System.out.println("Payment processed via Paytm");
    }
}

class GooglePay implements OnlinePayment {
    public void processPayment() {
        System.out.println("Payment processed via Google Pay");
    }
}
class code47
{
    public static void main(String[] args) {
        OnlinePayment p1 = new Paytm();
        OnlinePayment p2 = new GooglePay();

        p1.processPayment();
        p2.processPayment();
    }
}
