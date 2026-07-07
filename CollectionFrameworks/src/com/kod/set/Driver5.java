package com.kod.set;

import java.util.HashSet;

public class Driver5 {

	public static void main(String[] args) {
		HashSet<String> set = new HashSet<String>();
		
		set.add("BLR");
		set.add("Chennai");
		set.add("Delhi");
		set.add("Ahemadabad");
		set.add("Hydrabad");
		set.add("Amritsar");
		set.add("Amrabati");

		
		for (String element : set)
		{
			if (element .startsWith("A"))
			{
			System.out.println(element);
			
		    }
		}
		
	}

}
