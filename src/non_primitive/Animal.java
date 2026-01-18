package non_primitive;

public class Animal {
	
	public static void main(String []args) {
		Dog d = new Dog();
		Animal a = d; //upcasting
		if(a instanceof Cat) {
		Cat c = (Cat)a;
		c.meow(); 
		
		}else {
			Dog d1 = (Dog)a;
			d1.bark();
			
		}
		
	}
}
