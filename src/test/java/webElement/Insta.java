package webElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Insta {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		driver.findElement(By.name("email")).sendKeys("madhamsettypremajyothi3@gmail.com");
		driver.findElement(By.name("pass")).sendKeys("Premaaiud345@");
		//driver.findElement(By.id("Log in")).click();
		driver.findElement(By.name("email")).clear();
		driver.findElement(By.name("pass")).clear();
			}

}
