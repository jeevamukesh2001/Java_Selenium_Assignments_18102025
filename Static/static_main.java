package staticvariables;

public class static_main {

	public static void main(String[] args) {
		static1 s1 = new static1();
		System.out.println("Static a = "+static1.a);
		System.out.println("b = "+s1.b);
		static1.m1();
		s1.m2();
	}

}
