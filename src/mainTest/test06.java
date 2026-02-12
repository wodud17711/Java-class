package mainTest;

public class test06 {

	public static void main(String[] args) {
		BankAccount b = new BankAccount("임재영", 100000);
		
		b.deposit(10000);
		b.withdraw(5000);

	}

}

class BankAccount{
	private String accountHolder;
	private int balance;
	
	public BankAccount(String accountHolder, int balance) {
		this.accountHolder = accountHolder;
		this.balance = balance;
		System.out.printf("%s님%n잔액: %d원%n",this.accountHolder, this.balance);
	}
	
	public void deposit(int cash) {
		balance += cash;
		System.out.println(cash+"원 입금 후 잔액: "+this.balance);
	}
	
	public void withdraw(int cash) {
		balance -= cash;
		System.out.println(cash+"원 출금 후 잔액: "+this.balance);
	}
}