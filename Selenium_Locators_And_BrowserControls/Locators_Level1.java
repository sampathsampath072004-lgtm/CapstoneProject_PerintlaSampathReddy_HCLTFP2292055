package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators_Level1 {

	public static void main(String[] args) {
		 	WebDriver driver = new ChromeDriver();

	        String filePath = System.getProperty("user.dir")
	                + "\\src\\test\\java\\Practice\\student-portal.html";

	        driver.get("file:///" + filePath);

	        driver.manage().window().maximize();
	        
	        // Task 1: Locate the Username textbox using the ID locator and enter a test username
	        driver.findElement(By.id("username")).sendKeys("sampath");
	        
	        // Task 2: Locate the Password textbox using the Name locator and enter a test password.
	        driver.findElement(By.name("password")).sendKeys("Sam@123");
	        
	        //Task 3: Locate the Login button using a CSS Selector and click it.
	        driver.findElement(By.cssSelector("#loginBtn")).click();
	        
	        //Task 4: Locate the main page heading using the Tag Name locator and print its visible text
	        String text = driver.findElement(By.tagName("h1")).getText();
	        System.out.println(text);
	        
	        //Task 5: Locate the Students navigation link using the Link Text locator and click it.
	        driver.findElement(By.linkText("Students")).click();
	        
	        // Task 6: Locate the Reports navigation link using the Partial Link Text locator and click it.
	        driver.findElement(By.partialLinkText("Report")).click();
	        
	        // Task 7: Locate the Student Name field using the Class Name locator if a suitable class is available. If not, explain why that locator is unsuitable for the target.
	        //driver.findElement(By.name("studentName")).sendKeys("Sampath");
	        
	        //Task 8: Identify one page element using the XPath locator and demonstrate an interaction or retrieve its text.
	        System.out.println(driver.findElement(By.xpath("//label[contains(text(),'Student Name')]")).getText());
	}

}
