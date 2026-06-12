package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class get {
	
	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://www.youtube.com/");
	     Rectangle properties = driver.findElement(By.name("search_query")).getRect();
	   // properties.sendKeys("mr bean");
	    System.out.println(properties.getDimension());
	    System.out.println(properties.getHeight());
	    
	    /*System.out.println(properties.getDomAttribute("value"));
	    System.out.println(properties.getDomProperty("value"));
		System.out.println(properties.getCssValue("font-family"));
		System.out.println(properties.getCssValue("line-height"));
		System.out.println(properties.getCssValue("font-weight"));
		System.out.println(properties.getCssValue("font-weight"));
	    System.out.println(properties.getCssValue("font-size"));
	    System.out.println(properties.getSize());
	    System.out.println(properties.getSize().getHeight());
	    System.out.println(properties.getSize().getWidth());
	    System.out.println(properties.getSize().width);
	    System.out.println(properties.getLocation());
	    System.out.println(properties.getAccessibleName());
	    System.out.println(properties.getAriaRole());
	    System.out.println(properties.getRect());
	    */
	    
	    
    }
}