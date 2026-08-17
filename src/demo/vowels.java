package demo;

import java.util.Scanner;

import oops.AccessModifier;

public class vowels extends AccessModifier {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your name: ");
        String name = sc.next();

        System.out.println("Name = " + name);
        
        
        AccessModifier ac = new AccessModifier();
        vowels v = new vowels();
		System.out.println(v.p);
		

	}
	

}
