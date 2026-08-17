package demo;

public class swapwithvariable {

	public static void main(String[] args) {
		
		int a=2,b=7,temp;
		temp = a;
		a=b;
		b=temp;
		System.out.println("after swap values a ="+ a +" b= "+b);
		
		//without temp
		
		a = a+b;
		b=a-b;
		a=a-b;
		System.out.println("after swap values a ="+ a +" b= "+b);
		
		//check 23 and 45 are equal
		
		int x=23,y=45;
		String s = x==y?"equal":"not equal";
		System.out.println(s);
		
		int aa= 55, bb=70;
		System.out.println(aa<50 && aa<bb);
		
		int aaa=17;
		System.out.println(aaa%10);
		

	}

}
