package oops;

abstract class car
{
	abstract public void speed();
	abstract public void model();
	public void color()
	{
		System.out.println("black---");
	}
}

class bmw extends car
{

	@Override
	public void speed() {
		System.out.println("60---");
		
	}

	@Override
	public void model() {
		System.out.println("bmw--------");
		
	}
	
	
}

class kia extends car
{

	@Override
	public void speed() {
		System.out.println("45--");
		
	}

	@Override
	public void model() {
		System.out.println("kia--------");
		
	}
	
	
}

public class abstractclass {

	public static void main(String[] args) {
		bmw b = new bmw();
		b.speed();
		b.model();
		b.color();
		
		kia k = new kia();
		k.speed();
		k.model();
		k.color();

	}

}
