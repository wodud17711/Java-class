package mainTest;

public class test12 {

	public static void main(String[] args) {
		BankAccount2 ba = new BankAccount2(1000);

		ba.deposit(500);

		ba.withdraw(200);

		ba.getBalance();
	}

}

class BankAccount2 {
	private double balance;

	BankAccount2() {
		System.out.println("초기 잔액: " + balance);
	}

	BankAccount2(double cash) {
		balance = cash;
		System.out.println("초기 잔액: " + balance);
	}

	public void deposit(double cash) {
		balance += cash;
		System.out.println(cash + " 입금 후 잔액: " + balance);
	}

	public void withdraw(double cash) {
		balance -= cash;
		System.out.println(cash + " 출금 후 잔액: " + balance);
	}

	public void getBalance() {
		System.out.println("현재 잔액: " + balance);
	}
}