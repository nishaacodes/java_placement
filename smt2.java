class FundTransfer {

    double balance;
    String accountHolder;

    // 1. Default Constructor
    FundTransfer() {
        balance = 100000;
        accountHolder = "Mathi";
    }

    // 2. Parameterized Constructor
    FundTransfer(double balance) {
        this.balance = balance;
        accountHolder = "Mathi";
    }

    // 3. Parameterized Constructor with Two Parameters
    FundTransfer(double balance, String name) {
        this.balance = balance;
        accountHolder = name;
    }

    // 1. NEFT Transfer
    void transfer(long accountNo, double amount) {

        if (amount > 0 && amount <= balance) {

            balance = balance - amount;

            System.out.println("NEFT Transfer Successful");
            System.out.println("Account Number: " + accountNo);
            System.out.println("Amount: Rs." + amount);
            System.out.println("Transaction Fee: Rs.0");

        } else {
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }

    // 2. UPI Transfer
    void transfer(String upiId, double amount) {

        if (amount > 0 && amount <= 100000 && amount <= balance) {

            balance = balance - amount;

            System.out.println("UPI Transfer Successful");
            System.out.println("UPI ID: " + upiId);
            System.out.println("Amount: Rs." + amount);

        } else if (amount > 100000) {

            System.out.println("UPI Transfer Rejected");
            System.out.println("Maximum limit is Rs.1 Lakh");

        } else {
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }

    // 3. IMPS or NEFT Transfer
    void transfer(long accountNo, double amount,
                  boolean isImmediate) {

        if (isImmediate) {

            double fee = 5 + (5 * 18 / 100.0);
            double total = amount + fee;

            if (amount > 0 && total <= balance) {

                balance = balance - total;

                System.out.println("IMPS Transfer Successful");
                System.out.println("Account Number: " + accountNo);
                System.out.println("Amount: Rs." + amount);
                System.out.println("Transaction Fee: Rs." + fee);

            } else {
                System.out.println("Insufficient Balance or Invalid Amount");
            }

        } else {

            System.out.println("Processing through NEFT...");
            transfer(accountNo, amount);
        }
    }

    // 4. Mobile Wallet Transfer
    void transfer(String mobileNo, int amount) {

        if (amount > 0 && amount <= balance) {

            balance = balance - amount;

            System.out.println("Mobile Wallet Transfer Successful");
            System.out.println("Mobile Number: " + mobileNo);
            System.out.println("Amount: Rs." + amount);

        } else {
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }

    public static void main(String[] args) {

        // Constructor Overloading
        FundTransfer obj1 = new FundTransfer();

        FundTransfer obj2 = new FundTransfer(50000);

        FundTransfer obj3 = new FundTransfer(100000, "Mathi");

        System.out.println("Account Holder: " + obj3.accountHolder);
        System.out.println("Initial Balance: Rs." + obj3.balance);

        // Method Overloading
        obj3.transfer(123456789L, 5000.0);

        obj3.transfer("shan@upi", 2000.0);

        obj3.transfer(987654321L, 3000.0, true);

        obj3.transfer("9876543210", 1500);

        System.out.println("Remaining Balance: Rs." + obj3.balance);
    }
}

