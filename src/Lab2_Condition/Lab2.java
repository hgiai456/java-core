package Lab2_Condition;

import java.util.Scanner;

public class Lab2 {
	static double TinhChuViHCN(double dai, double rong) {
		return (dai + rong) * 2;
	}

	static double DienTichHCN(double dai, double rong) {
		return dai * rong;
	}

	static double CanhNhoNhat(double dai, double rong) {
		return Math.min(dai, rong);
	}

	static double TheTich(double canh) {
		return Math.pow(canh, 3);
	}

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Caculate volume(2) or acreage(1): ");
		int choice = scanner.nextInt();
		switch (choice) {
		case 1: {
			System.out.println("Enter Length: ");
			double length = scanner.nextDouble();
			System.out.println("Enter Width: ");
			double width = scanner.nextDouble();
			System.out.println("Acreage - Diện tích: " + DienTichHCN(length, width));
			System.out.println("Perimeter - Chu vi: " + TinhChuViHCN(length, width));
			System.out.println("Min side: " + CanhNhoNhat(length, width));
			scanner.close();
			break;
		}
		case 2: {
			System.out.println("Enter side: ");
			double side = scanner.nextDouble();
			System.out.println("Volume - thể tích " + TheTich(side));
			scanner.close();
			break;
		}

		default:
			System.out.println("Vui long thử lại. Nhập không hợp lệ. ");
		}

	}

}
