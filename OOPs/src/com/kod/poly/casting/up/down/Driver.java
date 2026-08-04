package com.kod.poly.casting.up.down;

class NetBanking{
	
}

class HDFCNetBanking extends NetBanking{
	
}

public class Driver {
	
	NetBanking nb0 = new NetBanking();//objects are referred by same class
	HDFCNetBanking nb00 = new HDFCNetBanking();

	NetBanking nb1 = new HDFCNetBanking();//UP CASTING : object of child class is referred by parent class
	HDFCNetBanking nb2 = (HDFCNetBanking)new NetBanking();//down casting : 

}
