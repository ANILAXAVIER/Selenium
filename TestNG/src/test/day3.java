package test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class day3 {
	@Parameters({"URL"})
	@Test	
	public void webloginCarLoan(String uname) {
		System.out.println("webcar");
		System.out.println(uname);
	}
	
	@Test@Parameters({"URL"})	
	public void mobileLoginCarLoan(String urlname) {
		System.out.println("mobilecar");
		System.out.println(urlname);
	}
	
	@Parameters({"URL"})
	@Test	
	public void mobileSignInCarLoan(String urlname) {
		System.out.println("mobilecarsignin");
		System.out.println(urlname);
	}
	
	@Test	
	public void mobileSignOutCarLoan() {
		System.out.println("mobilesignout");
	}
	@Test(dependsOnMethods = {"webloginCarLoan"})	
	public void APIloginCarLoan() {
		System.out.println("apicar");
	}
	
	@BeforeTest
	public void beforeTest1() {
		System.out.println("I am also there at first");
	}
	
	@AfterTest
	public void afterTest1() {
		System.out.println("I am there at last");
	}
	
	
}
