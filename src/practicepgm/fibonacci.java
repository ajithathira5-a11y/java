package practicepgm;
import java.util.Scanner;

public class fibonacci {

	public static void main(String[] args) {
		
//7- fibonacci
		
		int f=0,s=1,tem=0;
		System.out.println("enter n");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		for(int i=0;i<n;i++)
		{
			System.out.print(f+" ");
			
		    tem=f+s;
		    s=f;
		    f=tem;
		}
		
//8- 10 int and average
		int sum=0;
		System.out.println("enter 10 num");
		
		for(int i=0; i<5;i++)
		{
			int a1 = sc.nextInt();
			
			sum = sum+ a1;
			
		}
		System.out.println("average = "+(sum/5));
		
//9-to display alphabet
		
		for(char i= 'a';i<='z';i++)
		{
			System.out.println("alpt "+i);
		}
		
//10 - armstrong or not
		
		int res=0,rem;
		System.out.println("enter armstrong num");
		int arm = sc.nextInt();
		int temp= arm;
		
		while(arm != 0)
		{
			rem = arm % 10;
			res = res + (rem*rem*rem);
			arm = arm/10;
		}
		System.out.println("arm = "+res);
		
//11- prime or not
		System.out.println("enter prim ");
		int prim = sc.nextInt();
		int count=0;
		
		for(int i=2; i<prim; i++)
		{
			if(prim%i == 0)
			{
				count++;
				
			}
			
		}
		if(count == 0)
		{
			System.out.println("prim");
		}
		else
		{
			System.out.println("not prim");
		}
		
		
//12 - count of numbers
		
		System.out.println("enter numbers pos ng zero");
		int pos=0,neg=0,ze=0;
		char ch;
		
		do
		{
			int f1= sc.nextInt();
			if(f1 < 0)
			{
				neg++;
			}
			else if(f1 == 0)
			{
				ze++;
			}
			else
			{
				pos++;
			}
			
			System.out.println("do u want cntnw, y/n");
			ch = sc.next().charAt(0);
		}while(ch == 'Y' || ch == 'y');
		System.out.println("pos = "+pos+"neg= "+neg+"zero"+ze);
		
	}

}
