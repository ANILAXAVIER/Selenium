package test;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class day1 {

	@Test(dataProvider = "getData")	
	public void demo(String username,String password) {
		System.out.println("Hello");
		System.out.println(username);
		System.out.println(password);
	}
	
	@Test	
	public void ademo() {
		System.out.println("bye");
		System.out.println("post jira1");
		System.out.println("post jira2");
		System.out.println("post jira3");
	}
	
	
	@DataProvider
	public Object[][] getData() {
		Object[][] data= new Object[3][2];
		data[0][0]="anila";
		data[0][1]="123";
		
		data[1][0]="anil";
		data[1][1]="1232";
		
		data[2][0]="ania";
		data[2][1]="23";
		
		return data;
	}
}
