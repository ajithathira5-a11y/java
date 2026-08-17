package practicepgm;
import java.util.Scanner;

public class pattern {

	public static void main(String[] args) {
		// 1
//		   2 2
//		   3 3 3
//		   4 4 4 4

		
		System.out.println("enter size");
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		
		for(int i =1; i<=size;i++)
		{
			for(int j=1; j<=i;j++)
			{
				System.out.print(i+" ");
			}
			System.out.println();
		}
		
//count all words in a string
		int count = 0;
		String st = "hello luminar welcome jk 9 jhij";
		String[] s1 = st.split(" ");
		System.out.println("length = "+s1.length);
		for(String v:s1)
		{
			count++;
		}
		System.out.println("count = "+count);
		
//compare string
		String s3 = "hello";
		String s = new String("hiiii");
		
		System.out.println("s3 = "+s3);
		System.out.println("s = "+s);
		System.out.println(s3.equals(s));
		
		
//vowel/consonent
		char ch;
		
		do
		{
			char x = sc.next().charAt(0);
			
			switch(x)
			{
			case 'a':
			case 'e':
			case 'i':
			case 'o':
			case 'u':
				System.out.println("vowel");
				break;
			default :
				System.out.println("consonent");
				break;
			}
			
			
		System.out.println("do u want to cntnw, y/n");
		ch = sc.next().charAt(0);
		}while(ch == 'y' || ch == 'Y');
	}

}
