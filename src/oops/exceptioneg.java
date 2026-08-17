package oops;

import java.io.FileInputStream;
import java.io.FileNotFoundException;



public class exceptioneg {

	public static void main(String[] args) throws FileNotFoundException {
		
		try
		{
		int a=20,b=0;
		int c= a/b;
		System.out.println("alue c = "+c);
		}
		catch(Exception e)
		{
			System.out.println("ar ex");
			System.out.println(e.getMessage());
			
		}
		
		try
		{
		FileInputStream ob = new FileInputStream("E://hjh.pdf");
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}

	}

}
