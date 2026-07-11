package com.kod.poly.casting.up.down;

class NetBanking{
	
}

class HDFCNetBanking extends NetBanking{
	
}

public class Driver {
	
	NetBanking nb0 = new NetBanking();
	
	NetBanking nb1 = new HDFCNetBanking();//UP CASTING
	
	HDFCNetBanking nb2 = (HDFCNetBanking)new NetBanking();//down casting

}
