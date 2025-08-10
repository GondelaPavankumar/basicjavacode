package Assignment;

public class Assignement16 {
	
	static void add()
	{
		System.out.println("Addition");
	}
	static void add(int a,int b)
	{
		System.out.println("Sum is : "+ (a+b));
	}
	static void add(long a,long b)
	{
		System.out.println("Sum is : "+ (a+b));
	}
	

	public static void main(String[] args) {
		add();
		add(5,5);
		add(1000000000,1000000000);

	}

}
