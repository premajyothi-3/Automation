package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class name {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/accounts/login/?hl=en");
		driver.findElement(By.name("email")).sendKeys("madhamsettypremajyothi3@gmail.com");
		driver.findElement(By.name("pass")).sendKeys("Premaaiud345@");
	
	}

}
