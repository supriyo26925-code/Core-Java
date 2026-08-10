package com.kod.poly.override;

class Banking
{
	int amount = 100;
	public void fundTransfer(String accNo) //declared one method
	{
		System.out.println("Banking.fundTransfer().....");
	}

}

class HDFC extends Banking//child and parent--extends keyword making sure that parent and child
{//part of the inheritance - automatically non-private(fields and methods)of parent class are available here 
	//1.child can use that method as is
	//2.child can change the method's functionalities of parent class= overriding
	
	@Override
	//check rules
	//we can also remove the annotation - but to remove some typo mistake we introduced this annotation in java 5
	//you are telling compiler that you are overriding it 
	public void fundTransfer(String accNo)
	{
		//override= everything remains same,just logic change
		System.out.println("HDFC.fundTransfer()....."+amount);
	}
}

class SBI extends Banking
{
	//same method,just change the functionality
	public void fundTransfer(String accNo)
	{
		System.out.println("SBI.fundTransfer()....."+amount);
	}
}

public class Driver1 {
	public static void main(String[] args)
	{
		//create object of banking class
		//int amount = 100;//100 is type  of int
		Banking banking = new Banking();//new Banking() is a type of Banking...left side is reference and right side is actual object 
		banking.fundTransfer("34722");
		//compile time-fundTransfer(method should be available in banking)
		//run time-it will call the method from Banking class-- run time call only actual object 
		
		Banking b1 = new HDFC();//Parent type Banking can refer Child object
		b1.fundTransfer("455988453580");
		//compile time-(Banking b1)fundTransfer(method should be available in banking)
		//run time- (new HDFC())actual object is HDFC - so it will call the method of HDFC class- so output will be what is inside HDFC class--this is polymorphism.
		//method call happens on actual object type
		
		Banking b2 = new SBI();
		b2.fundTransfer("nullfidiffieww");
	// actual call happens on runtime based on the actual object type- called as dynamic dispatch
		//compiler does not know - what is object
		//at run time - actual object is created - actual method call happens at the run time
		//calling on b2...referring b2 ...SBI
		// auto upcasting: " Banking b2 = (Banking) new SBI(); "
	}

}

// cross question - if in line 6 - 	public void fundTransfer(String accNo) //declared one method
//if we change "fundTransfer" to "something"- what will happen
//during compiling time - it will check "Banking" class- is fundTransfer method there - no - compilation failure only
//at the run time - actual binding happens-- that will call the method of HDFC class

//How we are achieving poly-morphism- based on actual object type-method call happens by JVM -line 39- actual object type is - HDFC-it will call the fundTransfer of HDFC
//fundTransfer is a common method-in every classes

//-------------------------------------------------
//adding one more class - class SBI extends Banking
//------------------------------------------------
//ADVANTAGE
// designing banking system -- suppose 5-6 types of payment-- want to add 7 th payment--
//you poly morphism - you have to modify lot of code
