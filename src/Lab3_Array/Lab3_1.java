package Lab3_Array;

import java.util.Arrays;
import java.util.Scanner;

public class Lab3_1 {
	public static void PrintMultiplicationTable(int n) { // in bảng cửu chương
		int[] numbers = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		for (int i = 0; i < numbers.length; i++) {
			System.out.printf("%d x %d = %d \n", n, numbers[i], n * numbers[i]);
		}
	}

	public static void ArraysMinMax(int n) { // Tìm Max và min, sắp xếp nhỏ đến lớn
		Scanner s = new Scanner(System.in);
		int[] a = new int[n];
		for (int i = 0; i < a.length; i++) {
			System.out.printf("Nhập số %d: ", i + 1);
			a[i] = s.nextInt();
		}

		System.out.println("Mảng chưa sắp xếp: " + Arrays.toString(a));
		Arrays.sort(a);
		System.out.println("Mảng sắp xếp: " + Arrays.toString(a));
		int max = a[0];
		for (int i = 0; i < a.length; i++) {
			if (a[i] > max) {
				max = a[i];
			}
		}
		int min = a[0];
		for (int i = 0; i < a.length; i++) {
			if (a[i] < min) {
				min = a[i];
			}
		}
		System.out.println("Min: " + min);
		System.out.println("Max: " + max);
		s.close();
	}

	public static void CheckPrimeNumbers(int n) {// Kiểm tra sô nguyên tố
		int count = 0;
		for (int i = 2; i < n - 1; i++) {
			if (n % i == 0) {
				System.out.println("Ước số khác: " + i);
				count++;
				break; // Tìm được 1 ước số thì thoát khỏi vòng lặp luôn (break) không chạy ngầm
			}
		}
		if (count == 0) {
			System.out.printf("%d là số nguyên tố ", n);
		} else {
			System.out.printf("%d không là số nguyên tố ", n);
		}
	}

	public static void main(String[] args) {
//		System.out.println("===BẢNG CỬU CHƯƠNG===");
		System.out.print("Nhập lượng phần tử: ");
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		ArraysMinMax(n);
		s.close();
//		CheckPrimeNumbers(n);
//		PrintMultiplicationTable(100);
	}
}
