package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassCss {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		driver.findElement(By.cssSelector(".search-box-text")).sendKeys("Book");
		driver.findElement(By.cssSelector(".search-box-button")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".product-box-add-to-cart-button")).click();		}

}
