package oops;

public class MethodOverloading {

	public static void main(String[] args) {
		
		MethodOverloading m1 = new MethodOverloading();
		m1.add(2,1);
		m1.add(23.656,5.232);
		m1.add(23.434,9);
		m1.add(7,323.43);
		

	}
	
	
	public void add(int a, int b)
	{
		int c = a+b;
		System.out.println(" int int"+c);
	}
	
	public void add(double a, double b)
	{
		double c = a+b;
		System.out.println("d d"+c);
	}
	
	public void add(double a, int b)
	{
		double c = a+b;
		System.out.println("d i"+c);
	}
	
	public void add(int a, double b)
	{
		double c = a+b;
		System.out.println("i d"+c);
	}

}
