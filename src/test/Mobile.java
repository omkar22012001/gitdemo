package test;

import org.testng.annotations.Test;

public class Mobile {
	@Test
	public void mobileLogin() {
		System.out.println("mobileLogin");
	}
	
	@Test
	public void mobileLogout() {
		System.out.println("mobileLogout");
		System.out.println("New line added");
		System.out.println("One more new line added but by the user");
		
		System.out.println("Adding this line on the develop branch");
		
		System.out.println("Adding this line on the develop branch from the repo owner");
		
		System.out.println("Adding this line on the develop branch from the owner again!!!");
	}
}
