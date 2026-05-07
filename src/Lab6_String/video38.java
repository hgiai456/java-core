package Lab6_String;

import java.util.ArrayList;
import java.util.Scanner;

import Lab4_OOP.Student;

public class video38 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);

		Student st1 = new Student("Đàm Hòa Giai", 22);
		Student st2 = new Student("Martin Nguyễn", 22);
		Student st3 = new Student("Nguyễn Hoàng Như Lam", 22);

		ArrayList<Student> arr = new ArrayList<Student>();
		arr.add(st1);
		arr.add(st2);
		arr.add(st3);

		for (int i = 0; i < arr.size(); i++) {
			if (arr.get(i).getName().equals("Martin Nguyễn")) {
				System.out.println("Student name equal Martin Nguyễn: " + arr.get(i));
			}
			if (arr.get(i).getName().startsWith("Nguyễn")) {
				System.out.println("Student name startWith Nguyễn: " + arr.get(i));
			}
		}

		System.out.println("arr: " + arr);
		s.close();
	}
}
