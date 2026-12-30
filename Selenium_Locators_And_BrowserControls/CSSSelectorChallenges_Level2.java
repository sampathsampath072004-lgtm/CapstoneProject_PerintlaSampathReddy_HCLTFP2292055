package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectorChallenges_Level2 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();

        String filePath = System.getProperty("user.dir")
                + "\\src\\test\\java\\Practice\\student-portal.html";

        driver.get("file:///" + filePath);

        driver.manage().window().maximize();
        
		//CSS-1: Locate the student search textbox using its placeholder attribute
        driver.findElement(By.cssSelector("input[placeholder='Search by roll number']")).sendKeys("23761A0544");
        
        // CSS-2: Locate the Add Student button using its tag and class information.
        driver.findElement(By.cssSelector("button[class='action-btn']"));
        
        // CSS-3: Locate all input elements using a CSS Selector and display the total number found
        List<WebElement> inputs = driver.findElements(By.cssSelector("input"));
        System.out.println("Total input elements: " + inputs.size());
        
        //CSS-4: Locate the email textbox using two HTML attributes in one CSS Selector
        driver.findElement(By.cssSelector("input[id='studentEmail'][name='studentEmail']")).sendKeys("sam@gmail.com");
        
        // CSS-5: Locate the Save Student button using its ID.
        driver.findElement(By.cssSelector("button#saveStudentBtn")).click();
        
        //CSS-6: Locate all navigation links inside the main navigation section
        List<WebElement> links = driver.findElements(By.cssSelector("a"));
        System.out.println("total links are: "+links.size());
        
        //CSS-7: Create a CSS Selector for an input element that has a specific type and name.
        driver.findElement(By.cssSelector("input[type='password'][name='password']")).sendKeys("123");
        
        //CSS-8: Demonstrate the use of ID selector, class selector, attribute selector, descendant selector and direct-child selector.Record the selector you create for each case.
        
        
        
        
	}

}
