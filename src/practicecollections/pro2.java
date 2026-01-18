package practicecollections;

import java.util.*;

public class pro2 {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		ArrayList  a = new ArrayList();
		a.add(10);
		a.add(2.5);
		a.add('k');
		a.add(true);
		a.add("shivin");
		
		Stu s = new Stu(101,"shiv");
		a.add(s.id);
		a.add(s.name);
		
		a.add(new Stu(102 , "dingi"));
		System.out.println(a);
		
		//**************************************// new program // ***********************************//
		
		ArrayList<Stu> an = new ArrayList<>();
		an.add(new Stu(105,"abc"));
		an.add(new Stu(106,"def"));
		System.out.println(an);
	
		int sid = sc.nextInt();
		boolean found = false;
//		for(Stu s1 : an) {
//			if(s1.getid() == sid) {
//				found = true;
//				break;
//			}
//		}
		
		ListIterator<Stu> it = an.listIterator();
		

		while (it.hasNext()) {
		    Stu s1 = it.next();
		    if (s1.getid() == sid) {
		        found = true;
		        break;
		    }
		}
		
		if(!found) {
			System.out.println("not found");
		}else {
			System.out.println("founded");
		}
	}
}
class Stu{
	int id;
	String name;
	
	Stu(int id , String name){
		this.id = id;
		this.name = name;
	}
	
//	@Override
	public String toString() {
		return (id +", "+name);
	}
	
	public int getid() {
		return id;
	}
}
