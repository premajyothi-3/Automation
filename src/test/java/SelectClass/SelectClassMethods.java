package SelectClass;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
 import org.openqa.selenium.support.ui.Select;

public class SelectClassMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(18));
		driver.get("https://www.selenium.dev/selenium/web/formPage.html");
		WebElement dropdown = driver.findElement(By.id("multi"));
		Select sel = new Select (dropdown);  
	    System.out.println(sel.isMultiple());
		
		//deselect
		sel.deselectByValue("eggs");
		sel.deselectByIndex(2);
		
		//select
		sel.selectByIndex(2);
		sel.selectByVisibleText("Onion gravy");
		sel.selectByIndex(1);
		sel.selectByIndex(0);
		
		
		//All selected options
		WebElement first = sel.getFirstSelectedOption();
		System.out.println("First Select Option :" +first.getText());
		
		
		List<WebElement> all = sel.getAllSelectedOptions();
		for (WebElement element : all ) {
			String text = element.getText();
			System.out.println(text);
		}
			
			List<WebElement> options = sel.getOptions();
		     for (WebElement element : options) {
		    	 String text = element.getText();
					System.out.println(text);
				}
		     
		 sel.deselectAll();
}
		
		
}


