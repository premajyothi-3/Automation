package SelectClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollMethods {
public static void main(String[] args) throws InterruptedException{
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(18));
		driver.get("https://demowebshop.tricentis.com/");
		 Actions act	= new Actions(driver);
		 WebElement Scroll = driver.findElement(By.linkText("Log in"));
		 //act.scrollToElement(Scroll).click(Scroll).perform();
		 act.scrollByAmount(0, 300).perform();
		 act.scrollByAmount(0, 300).perform();
		 act.scrollByAmount(0, -600).perform();
		 act.click(Scroll).perform();
}
}
