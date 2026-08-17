package demo;
import java.util.Scanner;

public class arraycountvalue {

	public static void main(String[] args) {
		int[] arr = new int[5];
		Scanner sc = new Scanner(System.in);
		System.out.println("enter ele");
		
		int pos=0,neg=0,ze=0;
		
		for(int i =0; i<5;i++)
		{
			arr[i] = sc.nextInt();
		}
		
		System.out.println("elements.......");
		for(int i =0; i<5;i++)
		{
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		for(int i=0;i<5;i++)
		{
			if(arr[i] <0)
			{
				neg++;
			}
			else if(arr[i] == 0)
			{
				ze++;
			}
			else
			{
				pos++;
			}
		}
		System.out.println("pos="+pos+"neg="+neg+"zero"+ze);
	}

}
