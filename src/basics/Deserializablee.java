package basics;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserializablee {
	public static void main(String[] args) {
		try {
			FileInputStream fis = new FileInputStream("D:\\july\\ibran.ser");
			
			ObjectInputStream ois = new ObjectInputStream(fis);
			S s1 = (S)ois.readObject();
			System.out.println(s1.name);
			System.out.println(s1.password);
			System.out.println(s1.Email);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
