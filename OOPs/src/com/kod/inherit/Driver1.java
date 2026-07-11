package com.kod.inherit;

class Employee{
	public String location;
	String band;
}
class Manager extends Employee{
	public void doSomething(){
	System.out.println(location);
	System.out.println(band);
	}
}
public class Driver1 {

}
