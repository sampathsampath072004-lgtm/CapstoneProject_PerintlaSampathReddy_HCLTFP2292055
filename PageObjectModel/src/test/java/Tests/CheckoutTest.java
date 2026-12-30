package Tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Pages.CheckoutInformationPage;

public class CheckoutTest {
	
	static WebDriver driver = new ChromeDriver();
	
	public static void main(String[] args) {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		CheckoutInformationPage checkoutinfo = new CheckoutInformationPage(driver);
		
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		driver.findElement(By.xpath("//a[@aria-label='Cart, empty']")).click();
		
		checkoutinfo.checkoutButton();
		
		checkoutinfo.firstName("sa");
		checkoutinfo.lastName("sah");
		checkoutinfo.postalCode("");
		
		checkoutinfo.continueMethod();
		checkoutinfo.errorMessageDisplay();
		
		
		
		//checkoutinfo.cancelMethod();
		
		//checkoutinfo.errorMessageDisplay();
		
		
		//driver.close();
		
		
		
	}

}
