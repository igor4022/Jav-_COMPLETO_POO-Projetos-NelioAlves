package entities;

public class Pessoa {
	private int id;
	private String name;
	private double salary;
	
	 public Pessoa(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	 

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}
	
	public void setSalary(double salary) {
		this.salary = salary;
	}

	public double getSalary() {
		return salary;
	}
	
	@Override
	public String toString() {
		return id + ", " + name + ", " + String.format("%.2f", salary);
	}
	
}
