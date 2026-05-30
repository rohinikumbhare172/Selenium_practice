package testNGsessions;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGAnnotations {

	@BeforeSuite
	public void statAppServer() {
		System.out.println("BS-- start the app server");
	}
	
	@BeforeTest
	public void createUSer() {
		System.out.println("BT-Create a test user");
	}
	
	@BeforeClass
	public void launchBrowser() {
		System.out.println("BC-- launch Browser");
	}
	
	@BeforeMethod
	public void loginToApp() {
		System.out.println("BM-- Login to app");
	}
	@Test
	public void searchTest() {
		System.out.println("Search Test");
	}
	
	@Test
	public void addToCartTest() {
		System.out.println("Add to Cart test");
	}
	
	@Test
	public void orderTest() {
		System.out.println("Order Test");
	}  
	
	@AfterMethod
	public void logout() {
		System.out.println("AM -- logout");
	}
	@AfterClass
	public void closeBrowser() {
		System.out.println("AC --close Browser ");
			
		}
	@AfterTest
	public void deleteUser() {
		System.out.println("AT-- delete the user");
	}
	@AfterSuite
	public void stopAppServer() {
		System.out.println("AS-- Stop app server");
	}
	
}
