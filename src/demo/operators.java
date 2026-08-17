package demo;

public class operators {

	public static void main(String[] args) {
		
		System.out.println("------------------arithmetic operators----------");
		
		int a=20,b=10;
		
		System.out.println("a+b = "+(a+b));
		System.out.println("a-b = "+(a-b));
		System.out.println("a*b = "+(a*b));
		System.out.println("a/b = "+(a/b));
		System.out.println("a%b = "+(a%b));
		
		
		System.out.println("------------------assignment operators----------");
		
		System.out.println("a+=b "+(a+=b));
		System.out.println("a-=b "+(a-=b));
		
		
		System.out.println("------------------relational operators----------");
		int vi=20, v=2;
		
		System.out.println(vi>v);
		
		System.out.println("------------------logical operators----------");
		String us = "abc";
		String pw = "123";
		System.out.println(us == "abc" && pw == "123");
		
		
		System.out.println("------------------unary operators----------");
		int n=3;
		System.out.println(n);
		System.out.println(++n);
		System.out.println(n++);
		System.out.println(n);
		
		System.out.println("------------------ternary operators----------");
		String st = vi>v?"vi greater":"v is greater";
		System.out.println(st);


	}

}
