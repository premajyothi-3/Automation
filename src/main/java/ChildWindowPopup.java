import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildWindowPopup {
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(18));
		Thread.sleep(5000);
		driver.get("https://www.shoppersstack.com/products_page/67");
	    driver.findElement(By.xpath("(//button[@type='button'])[3]")).click();
		
	    driver.switchTo().window("");
	    
	    
		}
}