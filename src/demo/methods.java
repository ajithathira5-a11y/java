package demo;

public class methods {

	public static void main(String[] args) {
		methods ob = new methods();
		ob.add();
		ob.sub(20,10);
		int mul_result = ob.mul(20,2);
		System.out.println("mul = "+mul_result);
		
		double div_result=ob.div();
		System.out.println("div = "+div_result);
		

	}
	
	//without returntype and parameter
	
	public void add()
	{
		int a=10,b=20,c;
		c = a+b;
		System.out.println("add = "+c);
	}
	
	//without return, with parameter
	
	public void sub(int a, int b)
	{
		int c=a-b;
		System.out.println("sub = "+c);
	}
	
	//with return and with parameter
	
	public int mul(int a, int b)
	{
		int c = a*b;
		return c;
	}
	
	//with return, without parameter
	
	public double div()
	{
		int a=20,b=2,c;
		c=a/b;
		return c;
	}

}
