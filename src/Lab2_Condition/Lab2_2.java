package Lab2_Condition;

import java.util.Scanner;

public class Lab2_2 {
	static void CaculateEquation2v() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter a: ");
		double a = scanner.nextDouble();
		System.out.print("Enter b: ");
		double b = scanner.nextDouble();

		if (a == 0 && b == 0) {
			System.out.println("Phương trình có vô số nghiệm. ");
		} else if (a == 0 && b != 0) {
			System.out.println("Phương trình vô nghiệm. ");
		} else {
			double x = -b / a;
			System.out.println("Result (KQ): " + x);
		}
		System.out.println("Done .");
		scanner.close();
	}

	static void CaculateEquation3v() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter a: ");
		double a = scanner.nextDouble();
		System.out.print("Enter b: ");
		double b = scanner.nextDouble();
		System.out.print("Enter c: ");
		double c = scanner.nextDouble();
		double delta = Math.pow(b, 2) - 4 * a * c;
		if (a == 0) {
			System.out.println("Phương trình có vô số nghiệm. ");
		} else {
			if (delta < 0) {
				System.out.println("Phương trình vô nghiệm. ");
			} else if (delta == 0) {
				double result = -b / (2 * a);
				System.out.println("Phương trình có nghiệm kép. => x = " + result);
			} else {
				double x1 = (-b + Math.sqrt(delta)) / (2 * a);
				double x2 = (-b - Math.sqrt(delta)) / (2 * a);

				System.out.println("Phương trình có 2 nghiệm riêng biệt: ");
				System.out.printf("=> x1 = %.3f", x1);
				System.out.printf("=> x2 = %.3f", x2);
			}
		}
		scanner.close();

	}

	public static void main(String[] args) {
		System.out.println("Phương trình bạn có bao nhiêu nghiệm chọn số tương ứng: \n" + "--- 2 nghiệm: 2 --- \n"
				+ "--- 3 nghiệm: 3 ---\n");
		System.out.print("Chọn: ");
		Scanner scanner = new Scanner(System.in);
		int choice = scanner.nextInt();
		switch (choice) {
		case 2: {
			CaculateEquation2v();
			scanner.close();
			break;
		}
		case 3: {
			CaculateEquation3v();
			scanner.close();
			break;
		}
		default:
			System.out.println("Lựa chọn bạn nhập không hợp lệ. ");
		}
	}
}
