package demo;

public class bankacnt {
	
	int acount_num;
	String holder_name;
	int balance;
	
	bankacnt(int acount_num,String holder_name,int balance )
	{
		this.acount_num = acount_num;
		this.holder_name = holder_name;
		this.balance = balance;
	}
	
	public void display()
	{
		System.out.println("acount num "+acount_num);
		System.out.println("holder name "+holder_name);
		System.out.println("balance "+balance);
	}

	public static void main(String[] args) {
		bankacnt a1 = new bankacnt(12,"abc",78);
		a1.display();
		
		bankacnt a2 = new bankacnt(23,"xyz",98);
		a2.display();
		a2.balance = 9089;
		a2.display();

	}

}
