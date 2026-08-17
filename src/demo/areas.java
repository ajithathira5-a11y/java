package demo;

import java.util.Scanner;

public class areas {

	public static void main(String[] args) {
		
		areas ob = new areas();
		ob.triangle();
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter circle radius  ");
		int r = sc.nextInt();
		
		double circle_area = ob.circle(r);
		System.out.println("circle area = "+circle_area);
		
		System.out.print("Enter rectangle l ");
		int l = sc.nextInt();
		System.out.print("Enter rectangle b ");
		int b = sc.nextInt();
		ob.rectangle(l,b);
		
		int square_area = ob.square();
		System.out.println("square area = "+square_area);
		

	}
	
	//without return and parameter
	public void triangle()
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter triangle base: ");
	    double b = sc.nextDouble();
	    
	    System.out.print("Enter triangle height: ");
        double h = sc.nextDouble();
	    

		double a = 0.5*b*h;
		System.out.println("traingle area = "+a);
	}
	
	//with return and parameter
	public double circle(int r)
	{
		double a = 3.14*r*r;
		return a;
	}
	
	//without return, with parameter
	public void rectangle(int l, int b)
	{
		int a = l*b;
		System.out.println("rectangle area = "+a);
	}
	
	//with return , without parameter
	public int square()
	{
		System.out.print("Enter square l ");
		Scanner sc = new Scanner(System.in);
		int l = sc.nextInt();
		int a = l*l;
		return a;
	}

}
