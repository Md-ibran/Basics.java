package basics;

public class A {
	int i =10;
	static String j="Devil Khan";
	static int Rollno = 32;
	String s= "Tamanna Bhatia";
	boolean b = true;
	static String name = "Bhadua";
	
	public static void main(String[] args) {
		A a1 = new A();
		System.out.println(a1.i);
		System.out.println(a1);
		System.out.println(A.Rollno);
		System.out.println(a1.s);
		System.out.println(a1.b);
		System.out.println(A.name);
		
	}

}
