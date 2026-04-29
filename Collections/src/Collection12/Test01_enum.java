package Collection12;

public class Test01_enum {
	public static void main(String[] args) {
		Course[] courses = Course.values();
		
		System.out.println("==================================");
		System.out.println("S.No\tCourse Name\tFee");
		System.out.println("==================================");
		
		for(Course course : courses) {
			System.out.println("  "+ (course.ordinal()+1) +"\t\t  "+ course.name()+"\t\t\t\t"+course.fee());
		}
		System.out.println("==================================");
		
	}
}
