package demo;

import java.util.Scanner;

public class largstArray {

	public static void main(String[] args) {
		System.out.println("enter size");
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		System.out.println("enter elements");
		for(int i=0; i<size;i++)
		{
			arr[i] = sc.nextInt();
		}
		
		int largest = arr[0];
		
		System.out.println("elemets are-------");
		for(int v:arr)
		{
			System.out.print(v+" ");
		}
		
		for(int j=1;j<size;j++)
		{
			if(arr[j]>largest)
			{
				largest=arr[j];
			}
		}
		
		System.out.println("largest = "+largest);

	}

}
