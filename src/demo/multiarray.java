package demo;
import java.util.Scanner;


public class multiarray {

	public static void main(String[] args) {
		System.out.println("enter row column");
		Scanner sc = new Scanner(System.in);
		int row= sc.nextInt();
		int col = sc.nextInt();
		
		int[][] arr = new int[row][col];
		System.out.println("enter");
		
		for(int i=0; i<row; i++)
		{
			for(int j=0; j<col;j++)
			{
				arr[i][j] = sc.nextInt();
			}
		}
		
		System.out.println("elements----");
		for(int i=0; i<row; i++)
		{
			for(int j=0; j<col;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
//sum
		int sum=0;
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				sum = sum+arr[i][j];
			}
		}
		System.out.println("sum = "+sum);

//		for(int[] v:arr)
//		{
//			for(int v1:v)
//			{
//				System.out.println(v1);
//			}
//		}
//------string
//		
//		System.out.println("enter row column");
//		Scanner sc = new Scanner(System.in);
//		int row= sc.nextInt();
//		int col = sc.nextInt();	
//		
//		String[][] sa = new String[row][col];
//		
//		System.out.println("enter string");
//		
//		for(int i=0;i<row;i++)
//		{
//			for(int j=0; j<col;j++)
//			{
//				sa[i][j] = sc.next();
//			}
//		}
//		
//		System.out.println("elements are");
		
//		for(int i=0;i<row;i++)
//		{
//			for(int j=0; j<col;j++)
//			{
//				System.out.print(sa[i][j]+" ");
//			}
//			System.out.println();
//		}
		
//for each loop
		
//		for(String[] v:sa)
//		{
//			for(String v1:v)
//			{
//				System.out.println(v1);
//			}
//		}
		
		

	}

}
