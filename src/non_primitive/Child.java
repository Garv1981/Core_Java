package non_primitive;

public class Child extends Parent {
	int id;
	String role;
	Child(int id , String role , String name , String address){
		super(name , address);
		this.id = id;
		this.role = role;
	}
	
	public static void main(String []args) {
		Child c = new Child(101,"student","aryan","delhi");
		Parent p = c;
		Child c1 = (Child)p;
		System.out.println(c1.name);
		System.out.println(c1.address);
		System.out.println(c1.id);
		System.out.println(c1.role);
		
	}
}
