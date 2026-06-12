package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Above {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com/");
		
	
		WebElement ref = driver.findElement(By.linkText("Home"));
	    driver.findElement(RelativeLocator.with(By.linkText("Shorts")).below(ref)).click();
		
		
	}
}
