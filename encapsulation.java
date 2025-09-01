package sample;


class Bank{

	private String accholder;

	private double Balance;


public Bank(String accholder,double Balance) {

	this.accholder = accholder;

	this.Balance = Balance;

}

void display() {

	System.out.println("acc_holder_name" +accholder + "\nBalance" + Balance);

}

//getter methods

public String getaccholder(){

	return accholder;

}

public double getBalance(){

	return Balance;

	}


//setter methods\

public void deposit(double amount) {

	if(amount>0) {

		this.Balance += amount;

		System.out.println("Successfully" +amount+"is deposited and current Balance is"+Balance);

	}

	else{

		System.out.println("Amount can't be zero");

		}

	}

public void withdraw(double amount) {

	if(Balance>=amount) {

		this.Balance -= amount;

		System.out.println("Successfully"+amount+"is withdrawn and current Balance is"+Balance);

	}

		else {

			System.out.println("Amount can't be withdrawn ad the account Balance is insufficient.");

		}	

	}

}

public class encapsulation {

	public static void main(String[] args) {

	Bank acc = new Bank("slesha",100000);

	System.out.println("Bank holder name is:"+acc.getaccholder());

	System.out.println("Bank holder name is:"+acc.getBalance());

	acc.deposit(10000);

	acc.withdraw(5000);

	System.out.println("Bank holder name is:"+acc.getBalance());

}	

}
