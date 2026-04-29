package Collection07;

public class Sa {
	private int a;
	private int b;
	public Sa(int a, int b) {
		super();
		this.a = a;
		this.b = b;
	}
	public int getA() {
		return a;
	}
	public void setA(int a) {
		this.a = a;
	}
	public int getB() {
		return b;
	}
	public void setB(int b) {
		this.b = b;
	}
	
	@Override
	public boolean equals(Object obj) {
		System.out.println(this+"\t"+obj);
		if(obj instanceof Sa s) {
			return this.a==s.a && this.b==s.b;
		}
		return false;
	}
	
	@Override
	public String toString() {
		return "Sa(a="+a+", b="+b+")";
	}
	
}
