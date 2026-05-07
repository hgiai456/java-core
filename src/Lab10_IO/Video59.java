package Lab10_IO;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Video59 {
	public static void main(String[] args) throws IOException {

		FileInputStream in = null; // Read data from xanadu.txt
		FileOutputStream out = null; // Write data into file outagain.txt

		try {
			in = new FileInputStream("./src/Lab10_IO/input.txt");
			out = new FileOutputStream("outagain.txt");
			int c;

			while ((c = in.read()) != -1) {
				out.write(c);
			}
		} finally {
			if (in != null) {
				in.close();
			}
			if (out != null) {
				out.close();
			}
		}
	}
}
