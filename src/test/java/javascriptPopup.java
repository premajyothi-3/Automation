import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javascriptPopup {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		//accept
		/*driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(5000);
		WebElement altbtn = driver.findElement(By.xpath("//input[@value='Search']"));
		altbtn.click();
		driver.switchTo().alert().accept();*/
		
		//dismiss		
		driver.get("https://www.selenium.dev/selenium/web/alerts.html#");
		driver.findElement(By.id("prompt")).click();
		Thread.sleep(5000);
		//driver.switchTo().alert().dismiss();
		
		//sendkeys
		driver.findElement(By.id("prompt")).sendKeys("hello");
		Thread.sleep(5000);
		driver.switchTo().alert().dismiss();
		
		 
		
		
		
		
		
	}
	
}
