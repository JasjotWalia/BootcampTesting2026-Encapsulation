package Encapsulation;

class BankAccount{
	private double balance;
	public void setBalance(double amount) {
		if(amount>0) {
			balance=amount;
		}
	}
	public double getBalance() {
		return balance;
	}
}

public class BankApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount acc=new BankAccount();
		acc.setBalance(9999.99);
		System.out.print("Account Balance is: "+acc.getBalance());
	}

}
