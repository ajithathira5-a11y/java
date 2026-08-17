package oops;

class parent
{
	int a=9;
	public void parentmtd()
	{
		System.out.println("parent");
	}
}


class child extends parent
{
	public void childmtd()
	{
		System.out.println("child");
	}
}

public class singleinheritance {

	public static void main(String[] args) {
		
		child c1 = new child();
		c1.parentmtd();
		System.out.println(c1.a);

	}

}
