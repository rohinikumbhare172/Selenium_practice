package testNGsessions;

import org.testng.annotations.Test;

public class DependsOnMethod {
	@Test
	public void loginTest() {
		System.out.println("login Test");
		}
	
	@Test(dependsOnMethods= "loginTest")
	public void searchTest() {
		System.out.println("Search Test");
		//int i=9/0;
	}
	
	@Test(dependsOnMethods="loginTest")
	public void addToCartTest() {
		System.out.println("Add to cart Test");
		}
}
