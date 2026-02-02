class Bank {
    double balance;
}

class SavingsAccount extends Bank {
    void addInterest() {
        balance += balance * 0.05;
        System.out.println("Savings Balance: " + balance);
    }
}

class CurrentAccount extends Bank {
    void deductCharges() {
        balance -= 500;
        System.out.println("Current Balance: " + balance);
    }
}
class code26
{

    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount();
        sa.balance = 10000;
        sa.addInterest();

        CurrentAccount ca = new CurrentAccount();
        ca.balance = 10000;
        ca.deductCharges();
    }
}
