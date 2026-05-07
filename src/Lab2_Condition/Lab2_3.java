package Lab2_Condition;

import java.util.Scanner;

public class Lab2_3 {
	public static void CaculateElectricFee(int e) {
		int money = 0;
		if (e <= 100) {
			money = e * 1000;
			System.out.printf("Electric Money = %d", money);
		} else {
			money = 100 * 1000 + (e - 100) * 1500;
			System.out.printf("Electric = %d; => ", e);
			System.out.printf("Electric Money = %d", money);
		}
	}

	public static void main(String[] args) {
		System.out.println("--- Chương trình tính tiền điện --- ");
		System.out.printf("Nhập số điện: ");
		Scanner scanner = new Scanner(System.in);
		int e = scanner.nextInt();
		CaculateElectricFee(e);
		scanner.close();
	}
}
