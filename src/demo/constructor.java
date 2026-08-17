package demo;

public class constructor {
	
	int stid;
	String stname;
	
	constructor(int stid,String stname)
	{
		this.stid = stid;
		this.stname = stname;
	}
	
	public void display()
	{
		System.out.println("stid = "+stid);
		System.out.println("stname = "+stname);
	}

	public static void main(String[] args) {
		
		constructor c1 = new constructor(8,"abc");
		
		System.out.println(c1.stid);
		System.out.println(c1.stname);
		
		c1.display();

	}

}
