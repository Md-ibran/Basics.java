package basics;

public class B {
	public static void main(String[] args) {
		B b1 = new B();
		b1.Test1();
		b1.Fest1();
		B.devil();
		B.Talib();
		B.Final();
		b1.Mahjabin();
	}
	
	public void Test1() {
		System.out.println("From Test 1");
	}
	
	public void Fest1() {
		int i = 23;
		String s = "devil";
		System.out.println(i);
		System.out.println(s);
	}
	public static void devil() {
		System.out.println("From Devil");
	}
	
	public static void Talib() {
		System.out.println("From Talib");
	}
	public static void Final() {
		System.out.println("From Final Bhadua");
		
	}
	
	public void Mahjabin() {
		System.out.println("I LOve You");
	}

}
