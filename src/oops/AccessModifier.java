package oops;

public class AccessModifier {
	
	private int a = 10;
	protected int b = 30;
	int c=4;
	public int p = 9;

	public static void main(String[] args) {
		
		AccessModifier ac = new AccessModifier();
		System.out.println(ac.a);
		
		System.out.println(ac.b);
		System.out.println(ac.p);

	}

}
