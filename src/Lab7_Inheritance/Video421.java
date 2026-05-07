package Lab7_Inheritance;

public class Video421 {
	public static void main(String[] args) {
		SinhVienIT it1 = new SinhVienIT("Java", "001", "Hòa Giai", 1000, 0.05, 9.5, 7);
		SinhVienCoKhi ck1 = new SinhVienCoKhi("Machine", "002", "Hiếu", 2000, 0.05, 9.5, 7);

		System.out.println("Sinh vien IT: " + it1.getName() + "- Avarage point of 2 subject: " + it1.getPoint());
		System.out.println(it1.toString());

		System.out.println("Sinh viên cơ khí: " + ck1.getName() + "- Avarage point of 2 subject: " + ck1.getPoint());
		System.out.println(ck1.toString());

		// => Thì đây là tính đa hình của class sinh viên khai báo Sinh viên và ta có
		// thể gán cho nó sau là sinhvien gì IT ? Cokhi
		// => Giúp code có thể kế thừa và thêm mới không cần xóa cái cũ thêm cái mới
//		SinhVien sv1 = new SinhVienIT("JavaScript", "001", "Hòa Giai", 1000, 0.05, 9.5, 7);
//		SinhVien sv2 = new SinhVienCoKhi("Auto Machine", "001", " Giai", 1000, 0.05, 9.5, 7);

	}
}
