package demo;

public class stringmethod {

	public static void main(String[] args) {
		String s1 = "hello";
		String s2 = "hi luminar";
		String s3 = "		Hello";
		
		System.out.println(s1.equals(s3));
		System.out.println(s1.equalsIgnoreCase(s3));
		System.out.println(s1==s3);
		
		System.out.println(s1.concat(s2));
		
		System.out.println(s2.contains("hi"));
		
		System.out.println(s3);
		System.out.println(s3.trim());
		
		System.out.println(s2.startsWith("hi"));
		System.out.println(s1.endsWith("luminar"));
		System.out.println(s2.endsWith("luminar"));
		
		System.out.println(s1.toUpperCase());
		System.out.println(s3.toLowerCase());
		
		System.out.println(s1.charAt(2));
		
		char[] arr = s2.toCharArray();
		for(char v:arr)
		{
			System.out.println(v);
		}
		
		String[] st = s2.split(" ");
		for(String v:st)
		{
			System.out.println(v);
		}
		
		System.out.println(s2.length());
		
		System.out.println(s1.substring(4));
		
		System.out.println(s2.replace("hi","kia"));
		

	}

}
