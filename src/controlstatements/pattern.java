package controlstatements;

public class pattern {

	public static void main(String[] args) {
		
//		* * * * * 
//		* * * * * 
//		* * * * * 
//		* * * * * 
//		* * * * * 
		int i=0,j=0;
		
		for(i=0 ; i<5;i++)
		{
			for(j=0;j<5;j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
		
		
//		*
//		* *
//		* * *
//		* * * *
		
		for ( i=1;i<=4;i++)
		{
			for(j=1;j<=i;j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
