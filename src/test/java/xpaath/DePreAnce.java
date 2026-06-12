package xpaath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DePreAnce {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.prokabaddi.com/");
		Thread.sleep(3000);
		System.out.println(driver.findElement(By.xpath("(//div[@class='table-data matches-won'])[5]/preceding-sibling::div[@class='table-data team']")).getText());
		System.out.println(driver.findElement(By.xpath("(//div[@class='table-row-wrap'])[9]//div[@class='table-data team']")).getText());	
	}

}
