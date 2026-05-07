package Lab2_Condition;

import java.util.Scanner;

public class Lab2_1 {
	static void CheckTax(double salary) {
		double tax = 0;
		if (salary < 10000000) {
			System.out.print("Don't pay tax");

		} else if (salary >= 10000000 && salary < 15000000) {
			tax = salary * 0.1;
			System.out.println("Must pay 10% tax base on salary, tax:" + tax);

		} else if (salary >= 15000000 && salary < 30000000) {
			tax = salary * 0.2;
			System.out.println("Must pay 20% tax base on salary, tax:" + tax);
		} else {
			tax = salary * 0.5;
			System.out.println("Must pay 50% tax base on salary, tax:" + tax);
		}
	}

	public static void main(String[] args) {
		// Variable
//		long so = 10;
//		so += 15; // => so = so + 15
//		so -= 20; // => so = so - 20
//		System.out.print(so);
		// if & else
//		int x = 10;
//		int y = 10;
//		if (x != y) {
//			System.out.print("The numbers are not same");
//		} else {
//			System.out.print("The numbers are same");
//		}
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter your salary: ");
		double salary = scanner.nextDouble();
		CheckTax(salary);
		scanner.close();
		;
	}

}
