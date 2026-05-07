package Lab7_Inheritance;

public class SinhVienCoKhi extends SinhVien {
	private String skill;
	private double scoreCNC;
	private double scorePLC;

	public SinhVienCoKhi(String skill, String id, String name, double price, double tax, double scoreCNC,
			double scorePLC) {
		super(id, name, price, tax);
		this.skill = skill;
		this.scoreCNC = scoreCNC;
		this.scorePLC = scorePLC;
	}

	public double getScoreCNC() {
		return scoreCNC;
	}

	@Override
	public String toString() {
		return "SinhVienCoKhi [skill=" + skill + ", scoreCNC=" + scoreCNC + ", scorePLC=" + scorePLC + "]";
	}

	public void setScoreCNC(double scoreCNC) {
		this.scoreCNC = scoreCNC;
	}

	public double getScorePLC() {
		return scorePLC;
	}

	public void setScorePLC(double scorePLC) {
		this.scorePLC = scorePLC;
	}

	public String getSkill() {
		return skill;
	}

	public void setSkill(String skill) {
		this.skill = skill;
	}

	@Override
	double getPoint() {
		return (this.scoreCNC + this.scorePLC) / 2;
	}

}
