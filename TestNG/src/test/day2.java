package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class day2 {
	@Test(groups= {"Smoke"})	
	public void demo2() {
		System.out.println("Hello2");
	}
	@Parameters({"URL"})
	@Test	
	public void ademo3(String urlname) {
		System.out.println("bye2");
		System.out.println(urlname);
	}
	@BeforeTest
	public void beforeTest() {
		System.out.println("I will execute first");
	}
}
