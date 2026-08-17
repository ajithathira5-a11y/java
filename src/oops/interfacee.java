package oops;

interface bike
{
	void speed();
	void colour();
//	void blue();
}

class Honda implements bike
{

	@Override
	public void speed() {
		System.out.println("speed honda");
		
	}

	@Override
	public void colour() {
		System.out.println("colour honda");
		
	}
	
}

class ola implements bike
{
	@Override
	public void speed() {
		System.out.println("speed ola");
		
	}

	@Override
	public void colour() {
		System.out.println("colour ola");
		
	}
}

public class interfacee {

	public static void main(String[] args) {
		bike ob = new Honda();
		ob.colour();
		ob.speed();
		
		ob = new ola();
		ob.speed();
		ob.colour();

	}

}
