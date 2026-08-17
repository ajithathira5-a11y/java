package demo;

import java.util.Scanner;

public class calculator {

	public static void main(String[] args) {
		char ch;
		
		Scanner sc = new Scanner(System.in);
		do
		{
		System.out.println("enter operation");
		char c = sc.next().charAt(0);
		
		System.out.println("enter inputs");
		int a = sc.nextInt();
		int b = sc.nextInt();
		
	
		switch(c)
		{
		case '+': 
			int s= a+b;
			System.out.println("sum = "+s);
			break;
			
		case '-':
			int u= a-b;
			System.out.println("sub = "+u);
			break;
		case  '*' :
			int m= a*b;
			System.out.println("mul = "+m);
			break;
		case '/':
			int d= a/b;
			System.out.println("div = "+d);
			break;
		default:
			System.out.println("invalid");
			break;
		}
		System.out.println("do u want to continue Y/N");
		ch = sc.next().charAt(0);
		}while(ch == 'Y' || ch == 'y');

	}

}
