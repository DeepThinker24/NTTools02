package Collection12;

public enum Course {
	C1(2500), C2(2500),DSA(6000), CJ(3500), AJ(3500), OR(3000), HTML(2000), PYTHON(6000);
	
	private double fee;
	
	private Course(double fee) {
		this.fee = fee;
	}
	
	public double fee() {
		return fee;
	}
}
