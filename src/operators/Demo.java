package operators;

public class Demo {

	public static void main(String[] args) {
	

		int marks = 70;
		int attendence = 80;
		String result = ((marks >= 40 && attendence > 75)?"pass":"fail");
		marks = (result == "pass" ? marks + 5 : marks);
		System.out.println(result);
		System.out.println(marks);
	}

}

