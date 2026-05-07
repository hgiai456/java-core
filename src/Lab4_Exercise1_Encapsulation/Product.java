package Lab4_Exercise1_Encapsulation;

import java.util.Scanner;

public class Product {
	// attributes private
	private String name;
	private double price;
	private double tax;

	// contructor(khong tham so)
	public Product() {

	}

	// contructor(co tham so)
	public Product(String name, double price, double tax) {
		this.name = name;
		this.price = price;
		this.tax = tax;
	}

	// Getter and Setter
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return this.price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public double getTax() {
		return this.tax;
	}

	public void setTax(double tax) {
		this.tax = tax;
	}

	public double getTaxPrice() {
		return this.price * this.tax;
	}

	public void EnterInformation() {
		Scanner s = new Scanner(System.in);
		System.out.print("Enter name: ");
		String name123 = s.nextLine();
		setName(name123);
		System.out.print("Enter price: ");
		double price123 = s.nextDouble();
		setPrice(price123);
		System.out.print("Enter tax: ");
		double tax123 = s.nextDouble();
		setTax(tax123);
		s.close();
	}

	public void OutputInformation() {
		System.out.println("Name: " + getName() + "; Price: " + getPrice() + " - Tax: " + getTax() + " - Tax Price: "
				+ getTaxPrice());
	}
}
