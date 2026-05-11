package org.Fb;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebookdemo {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		WebElement email = driver.findElement(By.name("email"));
		email.sendKeys("greeshma@gmail.com");
		
		Thread.sleep(3000);
		WebElement password = driver.findElement(By.id("pass"));
		password.sendKeys("greesh123");
		
		Thread.sleep(3000);
		WebElement login = driver.findElement(By.xpath("//button[contains(@class,'_42ft')]"));
		login.click();
		
		Thread.sleep(6000);
		driver.close();
		
		//tagname[contains(@attribute,'attributevalue')]
	}

}
