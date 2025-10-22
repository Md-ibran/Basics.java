package basics;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Files {
	public static void main(String[] args) {
		
		try {
			FileWriter fw = new FileWriter("D:\\july\\t10.txt", true);
			BufferedWriter bw =  new BufferedWriter(fw);
			bw.write("Mike");
			bw.newLine();
			bw.write(97);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
	
		
		
		
		
	}
	
	

}
