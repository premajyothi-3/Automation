import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Biryanii {

	public static void main(String[] args) throws IOException {
		WebDriver driver = null;
		FileInputStream fis = new FileInputStream("./src/main/resources/Commondata.properties");
        Properties pObj = new Properties();
        pObj.load(fis);
        String  URL = pObj.getProperty("url");
        String  USERNAME = pObj.getProperty("username");
        String  PASS = pObj.getProperty("pass");
        String BROWSER = pObj.getProperty("browser");
        
		
	
		if(BROWSER.equals("chrome"))
		 driver= new ChromeDriver();
		else if(BROWSER.equals("firefox"))
	     driver = new FirefoxDriver();			
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(18));
		driver.get(URL);
		driver.findElement(By.name("email")).sendKeys(USERNAME);
		driver.findElement(By.name("pass")).sendKeys(PASS);
		driver.findElement(By.xpath("//div[@aria-Label='Log in']")).click();
	}

}
