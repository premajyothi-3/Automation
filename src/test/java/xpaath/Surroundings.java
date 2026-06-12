package xpaath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Surroundings {
		public static void main(String[] args) throws InterruptedException {
			WebDriver driver= new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.amazon.in/");
			Thread.sleep(3000);
			driver.findElement(By.id("twotabsearchtextbox")).sendKeys("tv");
			driver.findElement(By.id("nav-search-submit-button")).click();
			System.out.println(driver.findElement(By.xpath("//span[.='Haier H5E Series 108cm (43) 4K Ultra HD Smart LED Google TV 43H5E']")));
		
		
	}

}
