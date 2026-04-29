package Collection01;

public class Student extends Person{
	public static void main(String[] args) {
		Student[] st = new Student[5];
		st[0]=new Student();
		st[1]=new Student();
		//st[2]=new Employee();->Employee cannot be resolved to a type
		//st[3]=new Admin();
		//st[4]=new Lion();
	}
}
