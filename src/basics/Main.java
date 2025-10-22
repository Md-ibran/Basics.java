package basics;

import java.io.*;

public class Main {
	public static void main(String[] args) {
		try {
			FileOutputStream fos = new FileOutputStream("D:\\july\\ibran.ser");
			S s1 = new S();
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(s1);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	

	
		
		
		
		
		
		
	
}
