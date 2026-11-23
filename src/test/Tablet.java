package test;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Tablet {
	
//	@BeforeMethod(groups= {"Smoke"})
//	public void beforeMethod() {
//		System.out.println("I will run before each test method of Tablet class");
//	}
//	
//	@AfterMethod
//	public void afterMethod() {
//		System.out.println("I will run after each test method of Tablet class");
//	}
	@Test(groups= {"Smoke"})
	public void tabletLogin() {
		System.out.println("TabletLogin");
	}
	
	@Test(groups= {"Smoke"})
	public void tabletLogout() {
		System.out.println("TabletLogout");
		Assert.assertTrue(false);
	}
	
	@Test(dataProvider="getCreds")
	public void tabletLogins(String user, String pass) {
		System.out.println("Case: "+user+" "+pass);
	}
	
	@DataProvider
	public Object[][] getCreds(){
		
		
		Object[][] data = new Object[3][2];
		data[0][0] = "CorrectUsername";
		data[0][1] = "CorrectPassword";
		
		data[1][0] = "IncorrectUsername";
		data[1][1] = "IncorrectPassword";
		
		data[2][0] = "LockedUsername";
		data[2][1] = "LockedPassword";
		
		return data;
	}
	
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("I will run before all the test methods included in the Suite are executed");
	}
	
	@AfterSuite
	public void afterSuite() {
		System.out.println("I will run after all the test methods included in the Suite are executed");
	}
}
