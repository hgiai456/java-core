package Lab6_String;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Video42 {
	private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"; // Đây là xác thực email =>
																					// Hgiai456@gmail.com (valid) !=
																					// giai456 (unvalid)

	public static boolean isValidEmail(String email) {
		return Pattern.matches(EMAIL_REGEX, email);
	}

	public static void main(String[] args) {
		Pattern pattern = Pattern.compile("[0-9]{6,}");// Tối thiểu 6 ký tự
		Matcher matcher = pattern.matcher("123456a");

		boolean valid = isValidEmail("Hgiai@gmail.com");

		System.out.println("Input String matches regex - " + valid);

		System.out.println("Input String matches regex - " + matcher.matches());
	}

}
