class Account {
    int accountNumber;
}

class LoanAccount extends Account {
    double loanAmount;

    void calculateEMI() {
        System.out.println("EMI calculated for loan: " + loanAmount);
    }
}
class code29
{



    public static void main(String[] args) {
        LoanAccount la = new LoanAccount();
        la.accountNumber = 12345;
        la.loanAmount = 500000;
        la.calculateEMI();
    }
}
