package oops;

import java.util.Scanner;

interface bank
{
	void acntinfo(String name);
	void balance();
	void withdraw();
	void deposit();
}

class SBI implements bank
{
	
	double currentbalance = 1000;
	static String bankname = "SBI";
	Scanner sc  = new Scanner(System.in);

	@Override
	public void acntinfo(String name) {
		System.out.println("enter your acnt num");
		long acntno = sc.nextLong();
		System.out.println("name: "+name+"  acnt num: "+acntno+"  bank name :"+bankname);
		
	}

	@Override
	public void balance() {
		System.out.println("balance = "+currentbalance);
		
	}

	@Override
	public void withdraw() {
		System.out.println("enter amt to withdraw :");
		int wa = sc.nextInt();
		currentbalance -= wa;
		System.out.println("final balance :"+currentbalance);
		
	}

	@Override
	public void deposit() {
		System.out.println("enter deposit amt ");
		int da = sc.nextInt();
		currentbalance += da;
		System.out.println("final balance "+currentbalance);
		
	}
	
}

public class prac3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter choice 1.acntinfo 2.balance 3.withdraw 4.deposit");
		int choice = sc.nextInt();
		
		SBI ob = new SBI();
		
		switch(choice)
		{
		case 1: ob.acntinfo("athira");
		break;
		case 2: ob.balance();
		break;
		case 3: ob.withdraw();
		break;
		case 4: ob.deposit();
		break;
		default:
			
			break;
		}

	}

}
