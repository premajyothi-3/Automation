package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoCss {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("#name")).sendKeys("Premajyothi");
		driver.findElement(By.cssSelector("#email")).sendKeys("madhamsettypremajyothi3@gmail.com");
		driver.findElement(By.cssSelector("#password")).sendKeys("Prema2233#");
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		
	
	}

}
