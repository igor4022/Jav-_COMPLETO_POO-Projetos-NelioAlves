package application;

import entities.Acount;
import entities.BusinessAcount;
import entities.SavingAcount;

public class Program {

	public static void main(String[] args) {
		
		Acount ac = new Acount(1001, "ALex", 0.0);
		BusinessAcount bac = new BusinessAcount(1002, "Maria", 0.0, 500.0);
		
		// UPCASTING
		
		Acount ac1 = bac;
		Acount ac2 = new BusinessAcount(1003, "Bob", 0.0, 200.0);
		Acount ac3 = new SavingAcount(1004, "Anna", 0.0, 0.01);
		
		// DPWNCASTING
		
		BusinessAcount ac4 = (BusinessAcount)ac2;
		ac4.loan(100.0);
		
		// BusinesAcount ac5 = (BusinessAcount)ac3;
		if(ac3 instanceof BusinessAcount) {
			BusinessAcount ac5 = (BusinessAcount)ac3;
			System.out.println("Loan!");
		}
		
		if(ac3 instanceof SavingAcount) {
			SavingAcount ac5 = (SavingAcount)ac3;
			ac5.updateBalance();
			System.out.println("Update!");
		}
	}

}
