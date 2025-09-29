package test;

import org.testng.annotations.Test;

public class day4 {
	@Test	
	public void webloginHomeLoan() {
		System.out.println("webhome");
	}
	
	
	@Test	
	public void mobileLoginHomeLoan() {
		System.out.println("mobilehome");
	}
	
	@Test(dependsOnMethods = {"webloginHomeLoan"} )	
	public void APIloginHomeLoan() {
		System.out.println("apihome");
	}
}
