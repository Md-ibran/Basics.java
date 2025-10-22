package basics;
@FunctionalInterface
interface A
{
	void show();
}

public class Demo {
	public static void main(String[] args) {
		 A obj = ()->
		 {
			 System.out.println("hi in showq");
		 };
		 obj.show();
	}
}
	


