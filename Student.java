//Student details
public class Student {
	String name="Adhishesagan";
	int roll_number = 101;
	void Display() {
		String college = "ABC college of Engineering";
		System.out.println("Name: "+name + "\nRoll Number: "+roll_number +"\nCollege Name: "+college);
	}
	public static void main(String[] args) {
		Student detail= new Student();
		detail.Display();
	}

}
