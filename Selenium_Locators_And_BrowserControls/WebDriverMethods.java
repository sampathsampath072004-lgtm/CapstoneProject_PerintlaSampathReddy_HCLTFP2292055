package Practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethods {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();

//        String filePath = System.getProperty("user.dir")
//                + "\\src\\test\\java\\Practice\\student-portal.html";
//
//        driver.get("file:///" + filePath);
		
		//driver.get("https://testautomationpractice.blogspot.com/");

        //driver.manage().window().maximize();
        
        // Exercise 1: Launch Chrome and open a website of your choice.
        //driver.get("https://youtube.com");
        
        // Exercise 2: Print the webpage title and current URL.
        //System.out.println(driver.getTitle());
        
        // Exercise 3: Open a second website using navigate().to().
        //driver.navigate().to("file:///E:/sampath/seleniumwebdriver/src/test/java/Practice/student-portal.html#dashboard");
        
        // Exercise 4: Move backward, forward and refresh the page
        //driver.navigate().back();
        //driver.navigate().forward();
        //driver.navigate().refresh();
        
        //• Exercise 6: Read the browser window's current size and position.
        //System.out.println(driver.manage().window().getSize());//(1552, 832)
        //System.out.println(driver.manage().window().getPosition());//(-7, -7)

        //Exercise 7: Open a link that launches a new tab, switch to that tab, print its title, and return to the original tab.
        
		driver.get("https://chatgpt.com/c/6b29f650-8b94-83e8-905d-a6bf6c258108");
		driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://testautomationpractice.blogspot.com/");
        System.out.println("Title of the page: "+driver.getTitle());
        Set<String> ids =driver.getWindowHandles();
       
        List<String> newid = new ArrayList<>(ids);
        driver.switchTo().window(newid.get(0));
        System.out.println(driver.getTitle());
        
        
        // Exercise 8: Use a practice page containing an iframe; switch into it, locate an element, and return to the main page.
        //driver.switchTo().frame(0);
        //driver.switchTo().defaultContent();
        
        // Exercise 9: Handle a JavaScript alert and a confirmation dialog on a practice page.
        //driver.findElement(By.xpath("//button[@id='alertBtn']")).click();
        //driver.switchTo().alert().accept();
        
        // Exercise 10: Read the cookies for a test domain and delete a named test cookie.
        //driver.get("https://chatgpt.com/c/6b29f650-8b94-83e8-905d-a6bf6c258108");
        
        //add cookie
        //Cookie testCookie = new Cookie("testKey","testValue");
        //driver.manage().addCookie(testCookie);
        
        //reads all cookies
        //Set<Cookie> cookie = driver.manage().getCookies();
        
        //getting names
        //for(Cookie c:cookie) {
        //	System.out.println(c.getName());
        //}
        
        //delete a cookie
        //driver.manage().deleteCookieNamed("testKey");
        //driver.manage().deleteAllCookies();
        
        //validation
        //System.out.println(driver.manage().getCookieNamed("testKey"));
        
        
        //Exercise 11: Set an implicit wait and a page-load timeout.
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        
        // Exercise 12: Demonstrate the difference between close() and quit() in two separate runs
        //driver.get("https://chatgpt.com/c/6b29f650-8b94-83e8-905d-a6bf6c258108");
        //driver.switchTo().newWindow(WindowType.TAB);
        //driver.close();//closes the one window at a time
        //Thread.sleep(1000);
        //driver.quit();//closes all the windows at a time
        

	}

}
