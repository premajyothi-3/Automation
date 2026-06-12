package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class notitficationPopup {
	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeOptions opt =new ChromeOptions();
		opt.addArguments("--disable-notofications");
		
		
		WebDriver driver= new ChromeDriver(opt);
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.get("https://www.easemytrip.com/?");
}}
