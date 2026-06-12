package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Id {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/register");
		Thread.sleep(2000);
		driver.findElement(By.id("gender-female")).click();
		
		driver.findElement(By.id("FirstName")).sendKeys("Premajyothi");
		driver.findElement(By.id("LastName")).sendKeys("Madhamsetty");
		driver.findElement(By.id("Email")).sendKeys("madhamsettypremajyothi3@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Madhamsetty#3");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Madhamsetty#3");
		driver.findElement(By.id("register-button")) .click();
		
		
		
	}
}
