package com.opencart;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchUrl {

	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.get("https://maven.apache.org/install.html");
		driver.manage().window().maximize();
		driver.quit();

	}

}
