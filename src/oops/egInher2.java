package oops;

interface basicAnimal
{
	void eat();
	void sleep();
}

class monkey
{
	public void jumb()
	{
		System.out.println("jumb");
	}
	
	public void bite()
	{
		System.out.println("bite");
	}
}

class human extends monkey implements basicAnimal
{
	public void speak()
	{
		System.out.println("spaek");
	}

	@Override
	public void eat() {
		System.out.println("eat");
		
	}

	@Override
	public void sleep() {
		System.out.println("sleep");
		
	}
}

public class egInher2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
