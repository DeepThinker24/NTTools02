package Collection01;

public class Test {
	public static void main(String[] args) {
		Object[] obj= new Object[5];
		obj[0] = new Test();
		obj[4] = new Object();
		obj[1] = new Animal();
		obj[2] = new Person();
		obj[3] = new Student();
		obj[3] = 5;
		obj[3] = 5.5f;
	}
}
