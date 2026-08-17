package oops;


class phone1
{
	public void msg()
	{
		System.out.println("parent----");
	}
}

class iphone extends phone1
{

	@Override
	public void msg() {
		System.out.println("child==========");
		super.msg();
	}
	
}
public class MethodOverriding {

	public static void main(String[] args) {
		
		iphone p1 = new iphone();
		p1.msg();
		

	}

}
