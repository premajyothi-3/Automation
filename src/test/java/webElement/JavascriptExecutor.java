package webElement;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptExecutor {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
          JavascriptExecutor	jse= (JavascriptExecutor)driver;
            Thread.sleep(2000);
        jse.executeScript("window.scrollBy(0,500)");
Thread.sleep(2000);
jse.executeScript("window.scrollBy(0,300");
	}

	private void executeScript(String string) {
		// TODO Auto-generated method stub
		
	}

}