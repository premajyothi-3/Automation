package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Surroundings {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(3000);
		driver.findElement(By.id("ddate")).click();
		//driver.findElement(By.xpath("//input[@id='ddate']/../../..//li[@id='trd_3_13/05/2026']")).click();
		Thread.sleep(5000);
		for(id=0;id)
	    driver.findElement(By.xpath("//input[@id='ddate']/../..//li[@id='snd_3_11/11/2026']")).click();
	}

}
