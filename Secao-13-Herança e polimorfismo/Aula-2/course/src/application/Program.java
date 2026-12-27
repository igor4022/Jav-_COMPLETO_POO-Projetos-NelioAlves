package application;

import entities.Acount;
import entities.BusinessAcount;
import entities.SavingAcount;

public class Program {

	public static void main(String[] args) {
		
		Acount ac1 = new Acount(1001, "Alex", 1000.0);
		ac1.withdraw(200.0);
		System.out.println(ac1.getBalance());
		
		Acount ac2 = new SavingAcount(1002, "Maria", 1000.0, 0.01);
		ac2.withdraw(200.0);
		System.out.println(ac2.getBalance());
		
		Acount ac3 = new BusinessAcount(1003, "Bob", 1000.0, 500.0);
		ac3.withdraw(200.0);
		System.out.println(ac3.getBalance());
	}

}
