package giaidev;

import java.util.Scanner;

public class HelloWorld {
	public static void main(String[] args) {
		// Variable
//		int a = 6;
//		int b = 9;
//		int c = a + b;
//		System.out.println("Sum: " + c);
//		System.out.println("Sum: " + c);
//		int age = 22;
//		String name = "Giai";
//		System.out.printf("My name is %s, age: %d", name, age); // print string and int

		// Scanner
//		Scanner scanner = new Scanner(System.in);
//
//		System.out.println("Your name is ");
//		String name = scanner.nextLine();
//		System.out.println("Your age is ");
//		int age = scanner.nextInt();
//		System.out.printf("My name is %s, age: %d", name, age);

		// Math.max and min
//		int a = 6;
//		int b = 9;
//		int c = Math.max(a, b);
//		System.out.printf("Max = " + c);

//		System.out.println("FirstNumber = " + Math.pow(2, 3));// 2 mũ 3 = 8
//		int FirstNumber = scanner.nextInt();
//		System.out.println("SecondNumber = ");
//		int SecondNumber = scanner.nextInt();
//		System.out.printf("Max = " + Math.max(FirstNumber, SecondNumber));
//		System.out.printf("Min = " + Math.min(FirstNumber, SecondNumber));
//
//		scanner.close();

		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter your name: ");
		String name = scanner.nextLine();
		System.out.println("Enter your point: ");
		int point = scanner.nextInt();

		System.out.println("Student name: " + name);
		System.out.println("Point: " + point);
		scanner.close();
	}
}
