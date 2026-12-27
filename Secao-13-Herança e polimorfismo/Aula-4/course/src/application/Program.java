package application;

import entities.Acount;
import entities.BusinessAcount;
import entities.SavingAcount;
import jdk.internal.org.jline.terminal.TerminalBuilder.SystemOutput;

public class Program {

	public static void main(String[] args) {
		
		Acount x = new Acount(1020, "Alex", 1000.0);
		Acount y = new SavingAcount(1023, "Maria", 1000.0, 0.01);
		
		x.withdraw(50.0);
		y.withdraw(50.0);
		
		System.out.println(x.getBalance());
		System.out.println(y.getBalance());
	}
}
