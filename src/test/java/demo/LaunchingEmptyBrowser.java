package demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class LaunchingEmptyBrowser {

	public static void main(String[] args) throws InterruptedException  {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.hotstar.com/in/home");
		driver.get("https://www.instagram.com/");
		System.out.println(driver.getTitle());
	//	Thread.sleep(2909);
		String title=driver.getTitle();
		System.out.println(title);
		System.out.println(driver.getCurrentUrl());
	}

}

