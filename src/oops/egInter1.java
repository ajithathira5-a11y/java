package oops;

interface TVremote
{
	void channel();
	void volume();
	
}

interface smartTVremote extends TVremote
{

	 void lue();
	 void up();
	
}

class TV implements smartTVremote
{

	@Override
	public void channel() {
		System.out.println("channel");
		
	}

	@Override
	public void volume() {
		System.out.println("volume");
		
	}

	@Override
	public void lue() {
		System.out.println("lue");
		
	}

	@Override
	public void up() {
		System.out.println("up");
		
	}
	
}

public class egInter1 {

	public static void main(String[] args) {
		TV ob = new TV();
		
		ob.up();
		ob.lue();
		ob.channel();
		ob.volume();

	}

}
