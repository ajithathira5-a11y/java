package controlstatements;

public class largestof3 {

	public static void main(String[] args) {
		int a=3,b=6,c=8;
		
		if(a>b && a>c)
		{
			System.out.println("a gtr");
		}
		else if(b>a && b>c)
		{
			System.out.println("b gtr");
		}
		else
		{
			System.out.println("c gtr");
		}
		
		
		//age 24, weight 56
		
		int x=24,w=56;
		
		if(x>18)
		{
			if(w>50)
			{
				System.out.println("eligible");
			}
			else 
			{
				System.out.println("under weight");
			}
		}
		else
		{
			System.out.println("under age");
		}

	}

}
