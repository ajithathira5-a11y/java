package oops;


class phone
{
	public void call()
	{
		System.out.println("phone--");
	}
	
}

class samsung extends phone
{
	public void samdet()
	{
		System.out.println("samsung");
	}
}

class redmi extends phone
{
	public void redmidet()
	{
		System.out.println("redmi");
	}
}


public class hierarchial {

	public static void main(String[] args) {
		
		samsung s= new samsung();
		s.samdet();
		s.call();
		
		
		redmi r = new redmi();
		r.call();
		r.redmidet();



	}

}
