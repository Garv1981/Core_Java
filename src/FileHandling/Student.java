package FileHandling;
import java.io.*;
import java.io.Serializable;

public class Student implements Serializable{
	int id;
	String name;
	Student(int id , String name){
		this.id = id;
		this.name = name;
	}
	public static void main(String []args) throws IOException {
			//  serialization means java object convert into byte code format
		
		Student s = new Student(101,"dinga");
		FileOutputStream fs = new FileOutputStream("D:\\FileHandling\\student.txt");
		ObjectOutputStream os = new ObjectOutputStream(fs);
		
		os.writeObject(s);
		
		os.close();
		fs.close();
		
		
		
	}
}
