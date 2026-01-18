package Inheritance;
class Shape{
	String type;
	
	Shape(){
		
	}
	Shape(String type){
		this.type = type;
	}
}
class Triangle extends Shape{
	int base;
	int height;
	double area;
	
	Triangle(String type , int b , int h){
		super(type);
		this.base = b;
		this.height=h;
	}
	
	double ans() {
		area = 0.5*base*height;
		return area;
	}
		
}
class RightTriangle extends Triangle {

    RightTriangle(int base, int height) {
        super("Right Triangle", base, height);
        
    }

    void display() {
        System.out.println("Type   : " + type);
        System.out.println("Base   : " + base);
        System.out.println("Height : " + height);
        System.out.println("Area   : " + ans());
    }
}

public class MultiLevelInheritance {
	public static void main(String []args) {
		RightTriangle r = new RightTriangle(10,5);
		r.display();
	}
	
}
