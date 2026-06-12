package xpaath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.prokabaddi.com/");
		Thread.sleep(3000);
		System.out.println(driver.findElement(By.xpath("//p[.='P5']/ancestor::div[@class='table-row qualifier']//p[.='Haryana Steelers']")).getText());
		}
}