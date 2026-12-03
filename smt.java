class FundTransfer {

    double balance = 100000;

    // 1. NEFT Transfer
    void transfer(long accountNo, double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("NEFT Transfer Successful");
            System.out.println("Account Number: " + accountNo);
            System.out.println("Amount: Rs." + amount);
            System.out.println("Transaction Fee: Rs.0");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // 2. UPI Transfer
    void transfer(String upiId, double amount) {
        if (amount > 0 && amount <= 100000) {
            System.out.println("UPI Transfer Successful");
            System.out.println("UPI ID: " + upiId);
            System.out.println("Amount: Rs." + amount);
        } else {
            System.out.println("UPI Transfer Rejected");
            System.out.println("Maximum limit is Rs.1 Lakh");
        }
    }

    // 3. IMPS or NEFT Transfer
    void transfer(long accountNo, double amount,
                  boolean isImmediate) {

        if (isImmediate) {
            double fee = 5 + (5 * 18 / 100.0);
            double total = amount + fee;

            if (total <= balance) {
                balance = balance - total;
                System.out.println("IMPS Transfer Successful");
                System.out.println("Amount: Rs." + amount);
                System.out.println("Transaction Fee: Rs." + fee);
            } else {
                System.out.println("Insufficient Balance");
            }

        } else {
            System.out.println("Processing through NEFT...");
            transfer(accountNo, amount);
        }
    }

    // 4. Mobile Wallet Transfer
    void transfer(String mobileNo, double amount) {
        System.out.println("Mobile Wallet Transfer Successful");
        System.out.println("Mobile Number: " + mobileNo);
        System.out.println("Amount: Rs." + amount);
    }

    public static void main(String[] args) {

        FundTransfer obj = new FundTransfer();

        obj.transfer(123456789L, 5000.0);

        obj.transfer("shan@upi", 2000.0);

        obj.transfer(987654321L, 3000.0, true);

        obj.transfer("9876543210", 1500.0);
    }
}
