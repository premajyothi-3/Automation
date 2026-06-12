package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Enabled {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.shoppersstack.com/products_page/102");
		Thread.sleep(5000);
		Thread.sleep(5000);
		
		driver.findElement(By.name("Check Delivery")).sendKeys("143546");
		WebElement enabled = driver.findElement(By.id("Check"));
		Thread.sleep(5000);
		System.out.println(enabled.isEnabled());
		
		
		
	}
	
	
	
}
