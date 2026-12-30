package Practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElements {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();

        String filePath = System.getProperty("user.dir")
                + "\\src\\test\\java\\Practice\\student-portal.html";

        driver.get("file:///" + filePath);

        driver.manage().window().maximize();
        
        //Task 1: Use findElements() to collect all student table rows and print the number of rows.
        List<WebElement> tables = driver.findElements(By.xpath("//table[@id='studentTable']//tbody//tr"));
        for(WebElement tb:tables) {
        	System.out.println(tb.getText());
        }
        System.out.println("Total no of rows "+tables.size());
        
        //Task 2: Collect all navigation links and print the visible text of each link
        List<WebElement> links =  driver.findElements(By.xpath("//a"));        
        System.out.println("Total number of links: "+links.size());
        for(WebElement l:links) {
        	System.out.println(l.getText());
        }
        
        //Task 3: Search for a roll number that does not exist and verify that no student row is displayed.
        //driver.findElement(By.xpath("//input[@id='studentSearch']")).sendKeys("23CSE002");
        driver.findElement(By.xpath("//button[@id='searchBtn']")).click();//search operation
        
        //Task 4: Write a test that checks whether a locator returns zero, one or more elements.
        
        	List<WebElement> elements = driver.findElements(By.xpath("//input[contains(@id,'student')]"));

        	int count = elements.size();

        	if (count == 0) {
        	    System.out.println("Zero elements found");

        	} else if (count == 1) {
        	    System.out.println("One element found");

        	} else {
        	    System.out.println("More than one element found: " + count);
        	}
        
        	
        	// Task 5: Demonstrate the behavior of findElement() when no matching element exists. Handle the exception appropriately.
        	try{
        		driver.findElement(By.xpath("//input[@id='student']"));
        	}
        	catch(Exception e) {
        		System.out.println("Element not found");
        	}
        	
        	//Task 6: Two rows contain buttons with the same visible text. Locate the Edit button belonging only to the student with roll number 23CSE001.
        	System.out.println(driver.findElement(By.xpath("//table[@id='studentTable']//tbody//tr[1]//td//button[@class='action-btn editBtn']")).isDisplayed());
        	
        	// Task 7: Use an explicit wait before interacting with an element that may not be immediately ready
        	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        	// Task 8: After a page or DOM update, locate the required element again and explain why an earlier WebElement reference may become stale.
        	WebElement button = driver.findElement(By.id("loginBtn"));

        	// Page or DOM gets updated
        	driver.navigate().refresh();
        	
        	// Find the element again
        	WebElement button1 = driver.findElement(By.id("loginBtn"));


        	// Old reference may be stale
        	button1.click();
        
        
	}

}
