package com.selenium.corejavabrushup;

import com.selenium.demopack.CentralTraffic;
import com.selenium.demopack.ContinentTraffic;

public class AustrialianTraffic implements CentralTraffic, ContinentTraffic{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CentralTraffic traffic=new AustrialianTraffic();
		AustrialianTraffic traffic1=new AustrialianTraffic();
		ContinentTraffic traffic2=new AustrialianTraffic();
		traffic.redStop();
		traffic.flashYellow();
		traffic.greenGo();
		traffic1.walkOnSymbol();
		traffic2.trainSymobol();
	}

	@Override
	public void redStop() {
		// TODO Auto-generated method stub
		System.out.println("Red will STOP");
	}
	public void walkOnSymbol() {
		System.out.println("People need to cross the road");
	}

	@Override
	public void flashYellow() {
		// TODO Auto-generated method stub
		System.out.println("Yellow will READY");
	}
	
	@Override
	public void greenGo() {
		// TODO Auto-generated method stub
		System.out.println("Green will GO");
		
	}

	@Override
	public void trainSymobol() {
		// TODO Auto-generated method stub
		System.out.println("Red & Green will GO");
		
	}

}
