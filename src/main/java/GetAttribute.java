import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttribute {
	
	
	
		public static void main(String[] args) {
			WebDriver driver= new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.whatsapp.com/download");
			
			System.out.println(driver.findElement(By.xpath("(//span[.='Download'])[5]/..")).getAttribute("href"));
	

		
	}
}
