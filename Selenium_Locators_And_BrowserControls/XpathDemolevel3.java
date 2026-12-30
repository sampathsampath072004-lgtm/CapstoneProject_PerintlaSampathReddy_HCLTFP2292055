package Practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathDemolevel3 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
        String filePath = System.getProperty("user.dir")
                + "\\src\\test\\java\\Practice\\student-portal.html";

        driver.get("file:///" + filePath);

        driver.manage().window().maximize();
        
        //XPath-1: Write a relative XPath to identify the Student Management heading using its visible text.
        String name = driver.findElement(By.xpath("//h1[@id='portalTitle']")).getText();
        System.out.println(name);
        
        // XPath-2: Locate the Search button using normalize-space()
        driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();
        
        // XPath-3: Locate an input element whose ID contains the word 'student'
        //driver.findElement(By.xpath("//input[contains(@id,'studentName')]")).sendKeys("sam");
        
        //XPath-4: Locate an element whose ID starts with the text 'student'
        driver.findElement(By.xpath("//input[starts-with(@id,'student')]")).sendKeys("sam");
        
        //XPath-5: Locate the Email textbox by navigating from its Email label.
        driver.findElement(By.xpath("//input[contains(@id,'Email')]")).sendKeys("sam@gmail.com");
        
        // XPath-6: Locate the complete table row belonging to roll number 23CSE001
        List<WebElement> Table = driver.findElements(By.xpath("//table[@id='studentTable']//tbody//tr[1]"));
        for(WebElement tb:Table) {
        	System.out.println(tb.getText());
        }
        
        //XPath-7: Within the row for 23CSE001, locate only its Edit button.
        driver.findElement(By.xpath("//table[@id='studentTable']//tbody//tr[1]//td//button[@class='action-btn editBtn']"));
        
        //XPath-8: Write an XPath expression using two attributes with the AND operator
        driver.findElement(By.xpath("//input[@id='username' and @name='username'] ")).sendKeys("xys");
        
        //XPath-9: Use an XPath index to identify the second matching student row. Explain the limitations of depending on row position.
        List<WebElement> Table2 = driver.findElements(By.xpath("//table[@id='studentTable']//tbody//tr[2]"));
        for(WebElement tb:Table2) {
        	System.out.println(tb.getText());
        }
        
        //XPath-10: Identify a parent, child, ancestor, descendant, following-sibling and preceding-sibling relationship in the supplied webpage. Write one XPath for each relationship where the DOM supports it
        Boolean b = driver.findElement(By.xpath("//input[@id='studentSearch']/parent::section")).isDisplayed();
        System.out.println(b);
        
        
        
        
        
        
        
        
        
        
        
        
        

	}

}
