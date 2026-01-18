package operators;

public class One {
		public static void main(String []args) {
			int salary = 10000;
			int rating = 5;
			int experience = 10;
			boolean disciplinary_action = false;
			String result = (rating > 4 && experience > 5 && disciplinary_action == false)?"valid":"not valid";
			salary = (result == "valid")?salary+5000:salary;
			
			System.out.println(result);
			System.out.println(salary);
		}
}
