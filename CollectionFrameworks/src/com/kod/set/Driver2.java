package com.kod.set;

class Person2
{
	String firstName;
	String lastName;
	
	public Person2(String firstName, String lastName) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		
		//Name er jagay Nmae hoiy gechhilo - tai 10 minute laige gelo error correction karti karti
	}
	
	@Override
	public boolean equals(Object obj2)
	{
		Person2 p2 =(Person2) obj2;
		return this.firstName.equals(p2.firstName) & this.lastName.equals(p2.lastName);
	}
	
	@Override
	public int hashCode()// c capital
	{
		return this.firstName.hashCode()+this.lastName.hashCode();

	}
}
public class Driver2 {
	public static void main(String[] args)
	{
		Person2 p1 = new Person2("ajay","kumar");
		Person2 p2 = new Person2("ajay","kumar1");
		System.out.println(p1.equals(p2));//false
		System.out.println(p1.hashCode()+" "+p2.hashCode());

		
	}

}
