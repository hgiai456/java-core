package Lab9_Exception;

import java.util.Scanner;

public class Video53 {
	public static int NhapMaSV() {
		int result = 0;
		Scanner scanner = new Scanner(System.in);
		while (true) {
			System.out.print("Nhap ma so sinh vien: ");
			try {
				result = scanner.nextInt();
				break;
			} catch (Exception e) {
				System.out.println("Ma so sinh vien khong hop le");
				scanner.next();
			}
		}
		scanner.close();
		return result;

	}

	public static void main(String[] args) {
//		Scanner scanner = new Scanner(System.in);
//
//		try {
//			int x = scanner.nextInt();
//			System.out.println("run try ");
//		} catch (Exception e) {
//			System.out.println("run catch ");
//		} finally {
//			System.out.println("run finally ");
//
//		}

		try (Scanner scanner = new Scanner(System.in)) {
			int masv = NhapMaSV();
			Student std1 = new Student(masv, "Hoa Giai", 9.9, 22);
			System.out.println(std1.toString());
		} catch (Exception e) {
			System.out.println("Error from main");
		}

//		NhapMaSV();
	}
}
