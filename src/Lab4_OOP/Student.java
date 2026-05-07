package Lab4_OOP;

public class Student {
	// class attributes
	private String name;
	private int age;

	// This is contructor (khong tham so)
	public Student() {
		// Java auto create (hidden)
	}// but must be created to follow the standard

	// This is contructor(co tham so)
	public Student(String name, int age) {
		this.name = name;
		this.age = age;
	}// This function define object has attributes (name, age)

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	// class method
	void ShowInfomation() {
		System.out.println("Student name: " + name + "- Student age: " + age);
	}

	int Sum(int a, int b) {
		return a + b;
	}

	@Override
	public String toString() {
		return "Student name: " + name + "- Student age: " + age;
	}
}
