public class Account {
    private String bank;
    private int amount;

    public Account(String bank, int amount) {
        this.bank = bank;
        this.amount = amount;
    }

    public String getBank() {
        return bank;
    }

    public int getAmount() {
        return amount;
    }

    public void add(int plus) {
        amount += plus;
    }

    public void withdraw(int minus) {
        if (minus <= amount) {
            amount -= minus;
        } else {
            //System.out.println("Insufficient amount on the account.");
            throw new InsufficientException("Insufficient amount on the account. ");
        }

    }
}
