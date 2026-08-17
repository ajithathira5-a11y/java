package oops;


class member
{
	String name;
	int age;
	long phoneno;
	String adress;
	int salary;
	
	public void printdetails()
	{
		System.out.println("name = "+name);
		System.out.println("age = "+age);
		System.out.println("phoneno = "+phoneno);
		System.out.println("ads = "+adress);
		System.out.println("salary = "+salary);
	}
}

class Employee extends member
{
	String specialisation;
}

class manager extends member
{
	String department;
}


public class pracpgm {

	public static void main(String[] args) {
		
		Employee e1 = new Employee();
		e1.name = "abc";
		e1.adress = "kjhkj jhj";
		e1.phoneno = 9876543211l;
		e1.salary = 789798;
		e1.specialisation = "ec";
		e1.printdetails();
		
		
		
		manager m1 = new manager();
		m1.name = "xyz";
		m1.adress = "ffy56g6g nj";
		m1.phoneno = 064563211l;
		m1.salary = 8908;
		m1.department = "cs";
		m1.printdetails();
		
		
	

	}

}
