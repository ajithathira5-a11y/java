package oops;

class Animal
{
	public void animaldetail()
	{
		System.out.println("animal");
	}
}

class Dog extends Animal
{
	public void dogdetail()
	{
		System.out.println("dog");
	}
}

class Puppy extends Dog
{
	public void puppydetail()
	{
		System.out.println("puppy");
	}
}


public class multilevel {

	public static void main(String[] args) {
		
		Puppy p = new Puppy();
		p.puppydetail();
		p.dogdetail();
		p.animaldetail();

	}

}
