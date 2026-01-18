package programs;

public class Student {
	int id ;
	Student(int id){
		this.id = id;
	}
	public static void main(String []args) {
		Student st = new Student(101);
		System.out.println(st.id);
	}
}
