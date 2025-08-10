package Assignment;

public class Assignement27 {
	
	
	static void Assignement27()
	{
		System.out.println("Test Constructor ONE");
	}
	static void Assignement27(int a)
	{
		System.out.println("Test Constructor TWO INT A");
	}
	static void Assignement27(char b)
	{
		System.out.println("Test Constructor THREE CHAR B");
	}
	 void Assignement27(double b)
	{
		System.out.println("Test Constructor DOUBLE B");
	}
	
	public static void main(String[] args) {
		Assignement27();
		Assignement27(5);
		Assignement27('c');
		Assignement27 c1 = new Assignement27();
		c1.Assignement27(5.5);

	}

}
