package Lab5_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Video33 {
	public static void main(String[] args) {
//		int a = 10;
//		ArrayList<String> s = new ArrayList<String>();
//		s.add("Giai");
//		s.add("Hand Some");
//		s.add("Intelligent");
//
//		System.out.println(s.toString() + s.size());
//		s.remove(0);
//		System.out.println(s.toString() + " " + s.get(0));

		Scanner s = new Scanner(System.in);

		ArrayList<Double> list = new ArrayList<Double>();
		while (true) {
			System.out.print("Enter 1 number: ");
			double x = s.nextDouble();
			list.add(x);
			s.nextLine();
			System.out.print("Add more (Y/N):");
			String answer = s.nextLine();
			if (answer.equals("N") || answer.equals("n")) {
				break;
			}
		}

		System.out.println("check array: " + list.toString());
		double sum = 0;
		for (int i = 0; i < list.size(); i++) {
			sum += list.get(i);
		}
		System.out.println("Sum: " + sum);
		s.close();

	}
}
