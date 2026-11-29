package application;

import java.util.Locale;
import java.util.Scanner;
import java.util.jar.Attributes.Name;

import entities.Pessoa;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Quantas pessoas são: ");
		int quantidade = sc.nextInt();
		
		Pessoa[] pessoa = new Pessoa[quantidade];
		
		for(int i=0; i < quantidade; i++) {
			sc.nextLine();
			System.out.println(i + " Pessoa");
			System.out.print("Qual o seu id: ");
			int id = sc.nextInt();
			sc.nextLine();
			System.out.print("Qual o seu nome: ");
			String name = sc.nextLine();
			System.out.print("Qual o seu salário: ");
			double salary = sc.nextDouble();
			
			pessoa[i] = new Pessoa(id, name, salary);
		}
		
		System.out.print("Qual o id de que você quer aumentar o salario: " );
		int aumento = sc.nextInt();
		System.out.print("Quanto gostaria de aumentar em porcentagem: ");
		double porcentagem = sc.nextDouble(); 
		
		for(int i=0; i < quantidade; i ++) {
			if(aumento == pessoa[i].getId()) {
				double novoSalario = pessoa[i].getSalary() + (pessoa[i].getSalary() * porcentagem / 100);
				pessoa[i].setSalary(novoSalario);
			}
			
			System.out.println(pessoa[i].toString());
		}
		
		
	}

}
