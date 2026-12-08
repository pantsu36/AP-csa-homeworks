public class banki {
    double balance;
    static double total = 0;

    public banki(double money) {
        balance = money;
    }

/** deposits money */
    public void deposit(double tanxa) {
        if (tanxa > 0) {
            balance += tanxa;
            total += tanxa;
        }
    }

/** withdraws money */
    public void withdraw(double tanxa) {
        if (tanxa > 0 && tanxa <= balance) {
            balance -= tanxa;
            total += tanxa;
        }
    }

/** money transfer */
    public void transfer(banki other, double tanxa) {
        if (tanxa > 0 && tanxa <= balance) {
            balance -= tanxa;
            other.balance += tanxa;
            total += tanxa;
        }
    }

/** returns total transactions */
        public static double getTotalTransactions() {
        return total;
    }

    public static void main(String[] args) {
        banki andria = new banki(100 + (int)(Math.random()*101));
        banki anfisa = new banki(100 + (int)(Math.random()*101));
        banki iaroslav = new banki(100 + (int)(Math.random()*101));
        banki luka = new banki(100 + (int)(Math.random()*101));

        andria.deposit(20);
        anfisa.withdraw(30);
        iaroslav.transfer(luka, 50);

        System.out.println(getTotalTransactions());
    }
}
// teacher i didnt really understand how to begin the assignment so i used chatgpt to explain and generate--
// -- transfers and the end paragraph; also for javadocs. i hope it's not a problem, tho i still dont really understand javadocs that well.
