package basics;

public class E {
	
	E(int i ) {
		System.out.println(i);
	}
	E(String s) {
		System.out.println(s);
	}
	
	E(String s, int y, boolean b) {
		System.out.println(s);
		System.out.println(y);
		System.out.println(b);
		
	}
	
	public static void main(String[] args) {
		 new E(100);
		 new E(200);
		 new E("devil");
		 new E("Mahjabin", 23, true);
		 System.out.println("HEllo From mIan");
		
	}

}
