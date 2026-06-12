package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/registration/createAccount?");
		Thread.sleep(5000);
		driver.findElement( By.xpath("//div[@class='textWrap']")).click();
		driver.findElement(By.xpath("[type='button']"));
	    WebElement file = driver.findElement(By.id("resumeUpload"));
	    Thread.sleep(4000);
	    //file.sendKeys("file:///C:/Users/madha/Downloads/PremajyothiResume.pdf");
	    file.scrolltoElement(file).perf;
	    file.sendKeys("file:///C:/Users/madha/Downloads/PremajyothiResume.pdf");
		}
}
