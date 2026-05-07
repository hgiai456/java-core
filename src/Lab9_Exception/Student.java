package Lab9_Exception;

public class Student {
	private int masv;
	private String ten;
	private double diem;
	private int age;

	public Student(int masv, String ten, double diem, int age) {

		this.masv = masv;
		this.ten = ten;
		this.diem = diem;
		this.age = age;
	}

	public int getMasv() {
		return masv;
	}

	public void setMasv(int masv) {
		this.masv = masv;
	}

	public String getTen() {
		return ten;
	}

	public void setTen(String ten) {
		this.ten = ten;
	}

	public double getDiem() {
		return diem;
	}

	public void setDiem(double diem) {
		this.diem = diem;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Student [masv=" + masv + ", ten=" + ten + ", diem=" + diem + ", age=" + age + "]";
	}

}
