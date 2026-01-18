package FileHandling;

import java.io.*;

public class pro1 {
	public static void main(String []args) throws IOException{
		// creating folder using File class
		File f = new File("D:FileHandling");
		f.mkdir();
		// create sub folder using File class
		File f1 = new File("D:FileHandling\\File");
		f1.mkdir();
		
		File f2 = new File(f,"Handling");
		f2.mkdir();
		
		File f3 = new File(f,"Shivin");
		f3.mkdirs();
		
		// creating new file
		File a = new File(f1 , "a.txt");
		a.createNewFile();
		
		File b = new File(f1 , "b.txt");
		b.createNewFile();
		
		File c = new File(f1 , "c.txt");
		c.createNewFile();
		
//		System.out.println(a.getAbsolutePath());  to get the path of file
//		System.out.println(f1.getAbsolutePath());  
		
		// to print all the files in a folder
//		File[] folder = f1.listFiles();
//		if(folder != null) {
//			for(File ff : folder) {
//				System.out.println(ff.getName());
//			}
//		}
		
		// to write the data -- FileWriter
		FileWriter fw = new FileWriter(a);
		fw.write("hello guys");
		fw.write("\n"); // for writing in the next line
		fw.write("my name is Shivin");
		fw.close();
		
		BufferedWriter bw = new BufferedWriter(new FileWriter(b));
		bw.write("Hello Good Morning");
		bw.newLine();
		bw.write("Makar Sankranti");
		bw.close();
		
		// to read the file data (char by char)
		FileReader fr = new FileReader(a);
		int read;
		while((read = fr.read())!= -1) {
			System.out.println((char)read);
		}
		fr.close();
		
		//reading (line by line)
		BufferedReader br = new BufferedReader(new FileReader(b));
		String reading;
		while((reading = br.readLine()) != null) {
			System.out.println(reading);
		}
		
		// to delete a file
		c.delete();
	}
	
}
