public class BankAccount  {
    private double balance = 1000000;
    private final double MIN_BALANCE = 50000;

    public double getBalance() {
        return balance;
    }

    public void withdraw(double amount) throws InsufficientBalanceException, MinimumBalanceException {
        if(amount <= 0){
            throw new IllegalArgumentException("Số tiền rút phải lớn hơn 0!");
        }

        if(amount > balance){
            throw new InsufficientBalanceException("Số tiền rút vượt quá số dư hiện tại!");
        }

        if((balance - amount) <  MIN_BALANCE){
            throw new MinimumBalanceException("Số dư sau khi rút phải lớn hơn hoặc bằng " + MIN_BALANCE);
        }

        balance -= amount;
    }
}
