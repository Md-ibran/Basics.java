package basics;

public class C {
	static byte i = 20;
	byte j = 25;
	String s ;
	boolean b ;
	float f;
	char c;
	
	public static void main(String[] args) {
		C c1 = new C();
			System.out.println(c1.j);
			c1.test();
			System.out.println(c1.s);
			System.out.println(c1.b);
		    System.out.println(c1.c);
		    System.out.println(c1.f);
		
	}
	
	public void test() {
		C c2 = new C();
		System.out.println(C.i);
	}
	

}
