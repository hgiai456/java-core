//package Lab7_Inheritance;
//
//public class SinhVienIT extends SinhVien {
//	private String language;
//	private double scoreJava;
//	private double scoreHTML;
//
//	public SinhVienIT(String language, String id, String name, double price, double tax, double scoreJava,
//			double scoreHTML) {
//		super(id, name, price, tax); // Tạo và kế thừa những giá trị từ cha
//		this.language = language;
//		this.scoreHTML = scoreHTML;
//		this.scoreJava = scoreJava;
//	}
//
//	public String getLanguage() {
//		return language;
//	}
//
//	public void setLanguage(String language) {
//		this.language = language;
//	}
//
//	public void getMoney() {
//		System.out.println("run get money ... ");
//		super.info();
//		// Nếu gọi như thế này thì luôn luôn chạy thằng cha cùng sử dụng this là gọi
//		// chính nó
//		// this.info => if in front of info is this =>
//		// function void info in this class wiil be called
//
//	}
//
//	@Override
//	public String toString() {
//		return "SinhVienIT [language=" + language + ", scoreJava=" + scoreJava + ", scoreHTML=" + scoreHTML + "]";
//	}
//
//	public double getScoreJava() {
//		return scoreJava;
//	}
//
//	public void setScoreJava(double scoreJava) {
//		this.scoreJava = scoreJava;
//	}
//
//	public double getScoreHTML() {
//		return scoreHTML;
//	}
//
//	public void setScoreHTML(double scoreHTML) {
//		this.scoreHTML = scoreHTML;
//	}
//
//	public void info() {
//		System.out.println("get infomation from SinhVienIT");
//	}
//
//	@Override
//	double getPoint() {
//		return (this.scoreJava * 2 + this.scoreHTML) / 3;
//	}
//}
