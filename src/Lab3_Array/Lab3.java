package Lab3_Array;

import java.util.Arrays;

public class Lab3 {// Array and Loop For
	public static void main(String[] args) {
//		String[] clubs = { "Mu", "Mc", "Real" };
//
//		clubs[1] = "Cheseal";
//
//		String[] array = new String[10];
//
//		System.out.println("length array: " + clubs.length);
//
//		System.out.println("First element: " + clubs[0]);
//
//		System.out.println("run here array " + Arrays.toString(clubs));

		// Bài tập tạo 1 hàm nhập chuỗi ký tự sau đó cái hàm đó sẽ xử lý và xuất ra
		// chuỗi dài nhất cách nhau bởi dấu , mà

		// loop for
//		String[] cars = { "Volvo", "Toyota", "Porsche" };
//		for (int i = 0; i < cars.length; i++) {
//			System.out.printf("Xe " + (i + 1) + ": ");
//			System.out.println(cars[i]);
//			System.out.println(cars);
//			System.out.println(Arrays.toString(cars)); // convert từ Array sang kiểu String
//		}

		int[] arrays = { 5, 2, 3, 10, 7, 9 };

		for (int i = 0; i < arrays.length - 1; i++) {
			for (int j = i + 1; j < arrays.length; j++) {
				if (arrays[i] > arrays[j]) {
					int temp = arrays[i];// temp = 5
					arrays[i] = arrays[j]; // arrays[0] = 2
					arrays[j] = temp; // arrays[1] = 5

				}

			}

		}

		System.out.println(Arrays.toString(arrays));
//		Arrays.sort(arrays); // có lưu sắp xếp lại

//		System.out.println(Arrays.toString(arrays));

	}

}
