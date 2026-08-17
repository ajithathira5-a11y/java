package practicepgm;

import java.util.Scanner;

public class prac {

	public static void main(String[] args) {
	//1
		int var = 12;
		
		var++;
		System.out.println(var);
		
		++var;
		System.out.println(var);
		
		--var;
		System.out.println(var);
		
		var--;
		System.out.println(var);
		
		System.out.println(var++);
		
  //2
		int a=1000,b=750;
		System.out.println(a==b);
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a != b);
		
 //3-mul table
		Scanner sc = new Scanner(System.in);
		System.out.println("enter integer");
		int x = sc.nextInt();
		
		for(int i=1;i<10;i++)
		{
			System.out.println("mul table = "+(i*x));
		}
//4 -- sum of n 
		int sum=0,n=10;
		for(int i=0;i<=n;i++)
		{
			sum = sum+i;
		}
		System.out.println("sum = "+sum);
		
//5- revrsal 1234 to 4321
		
		System.out.println("enter number to reverse");
		int r = sc.nextInt();
		int temp = r;
		int rem,res=0;;
		
		while(r!=0)
		{
			rem = r%10;
			res = (res*10)+ rem;
			r = r/10;
		}
		System.out.println("reversed = "+res);
		
//6- sum of even and odd integers
		int sum_odd=0,sum_even=0;
		
		System.out.println("enter odd even num size");
		int num = sc.nextInt();
		
		
		for(int i = 0; i<num;i++)
		{
			int a1 = sc.nextInt();
			
			if(a1%2 != 0)
			{
				sum_odd = sum_odd +a1;
			}
			else
			{
				sum_even = sum_even + a1;
			}
		}
		System.out.println("oddsum = "+sum_odd+"even sum= "+sum_even);
		
		
		
	}
	

	
	
	
	
	
	

}
