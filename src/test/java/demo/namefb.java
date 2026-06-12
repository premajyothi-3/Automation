package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

publicpublic static void main(String[] args) { class namefb {

	
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.name("email")).sendKeys("madhamsettypremajyothi3@gmail.com");
		driver.findElement(By.name("pass")).sendKeys("Premaaiud345@");

	}

}
