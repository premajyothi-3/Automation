import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Submit {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https:w3schools.com/html/html_forms.asp");
		WebElement fname = driver.findElement(By.name("fname"));
		WebElement lname = driver.findElement(By.name("lname"));
		fname.clear();
		fname.sendKeys("Premajyothi");
		lname.clear();
		lname.sendKeys("Madhamsetty");
		driver.findElement(By.xpath("//input[@type='submit']")).submit();
	}
}
