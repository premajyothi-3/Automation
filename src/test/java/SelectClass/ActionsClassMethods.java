package SelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClassMethods {
	public static void main(String[] args) throws InterruptedException{
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(18));
		driver.get("https://demowebshop.tricentis.com/");
		
		/*Actions act = new Actions(driver);
		WebElement clickandhold = driver.findElement(By.linkText("Register"));
		
		act.clickAndHold(clickandhold).perform();
		Thread.sleep(3000);
		act.release(clickandhold).perform();*/
		Actions act = new Actions(driver);
		WebElement moveto = driver.findElement(By.linkText("Register"));
		act.moveToElement(moveto).perform();
		Thread.sleep(3000);
		act.click().perform();
		
	/*	WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(18));
		driver.get("https://www.selenium.dev/selenium/web/mouse_interaction.html");
		
	    Actions act	= new Actions(driver);
		//act.contextClick().perform();
		//act.click().perform();                                  //click
		
		WebElement click = driver.findElement(By.id("Clickable"));
		act.click(click).perform();                        //click(WE)
        act.doubleClick().perform();                                 //doubleClick
        act.doubleClick(click).perform();                  //DoubleClick(WE)
        act.contextClick().perform();                                //ContextClick
        act.contextClick(click).perform();                           //ContextClick(WE)*/
		
		
		
		
	}
}