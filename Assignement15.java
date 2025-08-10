package Assignment;

public class Assignement15 {
	
	
	Assignement15()
	{
		System.out.println("Below are the details of Person");
	}
	Assignement15(String a)
	{
		System.out.println("Name of the Person : Pavan");
	}
	Assignement15(int a)
	{
		System.out.println("Age : 28");
	}
	Assignement15(char a)
	{
		System.out.println("Job Role : Automation Specilist");
	} 
	Assignement15(double a)
	{
		System.out.println("Salary : 155344.9");
	}
	
	public static void main(String[] args) {
		new Assignement15();
		new Assignement15("String a");
		new Assignement15(5);
		new Assignement15('C');
		new Assignement15(7.9);
	}
	

}
