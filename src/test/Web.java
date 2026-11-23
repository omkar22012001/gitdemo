package test;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Web {
	
	@BeforeTest
	public void beforeTest() {
		System.out.println("I will run before all the test methods mentioned under"
				+ " the test tag including this Web class in the testng.xml file");
	}
	
	
	@Test(enabled=true)
	public void webLogin() {
		System.out.println("webLogin");
	}
	@Parameters("URL")
	@Test
	public void webLogout(String URL) {
		System.out.println("webLogout");
		System.out.println(URL);
	}
	
	@Test(dependsOnMethods= {"webLogout"}, timeOut= 4000)
	public void ALogin() {
		System.out.println("ALogin");
	}
	
	@AfterTest
	public void afterTest() {
		System.out.println("I will run after all the test methods mentioned under"
				+ " the test tag including this Web class in the testng.xml file");
	}
	
}
