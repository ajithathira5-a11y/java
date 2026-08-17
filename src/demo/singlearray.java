package demo;
import java.util.Scanner;

public class singlearray {

	public static void main(String[] args) {
		int[] arr = new int[5];
		System.out.println("enter arr ele");
		Scanner sc = new Scanner(System.in);
		for(int i=0; i<5;i++)
		{
			arr[i] = sc.nextInt();
		}
		
//		for(int i=0; i<5;i++)
//		{
//			System.out.println("elements ="+arr[i]); 
//		}		

		
		for(int v:arr)
		{
			System.out.println(v);
		}

	}

}
