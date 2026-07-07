package com.kod.set;


class Person
{
	public Person(String name) {
		super();
		this.name = name;
	}

	private String name;
	
//	private String name;  : select this line --> 
//	right click -->Generate constructor using Fields
//	ctrl // after selection multiple lines
	
//	public Person (String name)
//	{
//		super();
//		this.name = name;
//	}
	
	@Override
	public int hashCode()
	{
		return 434343533;
	}
	
}
public class Driver1 {
	public static void main(String [] args)
	{
		//Contract#1 : If two objects are equal then hash code must be same
		String s1 = "Supriyo";
		String s2 = "Supriyo";
		System.out.println(s1.hashCode()+" and"+ s2.hashCode());
		
		// contract 2; If two objects return same hash code ,objects may or may not be same
		//equal
		
		Person p1=new Person("Ajay");
		Person p2=new Person("Vijay");
		System.out.println(p1.hashCode()+" and "+ p2.hashCode()+" is p1 and p2 equal?"+p1.equals(p2));


		
	}
	

}
