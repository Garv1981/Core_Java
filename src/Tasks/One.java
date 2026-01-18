package Tasks;

public class One {
	public static void main(String []args) {
		int marks1 = 56;
		int marks2 = 60;
		int marks3 = 41;
		
		int total_marks = marks1 + marks2 + marks3;
		
		String result = (marks1 >= 40 && marks2 >=40 && marks3 >= 40) ? "Pass" : "Fail";
		
		
		System.out.println(result);
		System.out.println("Total marks (out of 300) : "+total_marks);
	}
}
