package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrderCompletePage {
	
private WebDriver driver;
	
	public OrderCompletePage(WebDriver driver) {
		this.driver = driver;
	}
	
	private By lblCompleteTitle = By.xpath("//h2[normalize-space()='Thank you for your order!']");
	private By lblConfirmationMessage = By.xpath("//div[@class='complete-text']");
	private By imgConfirmation = By.xpath("//img[@alt='Pony Express']");
	private By btnBackHome = By.xpath("//button[@id='back-to-products']");
	
	//Order completion heading
	public void orderCompletionHeading() {
		System.out.println("Order is Succesfully Placed "+driver.findElement(lblCompleteTitle).getText());
	}
	
	// Order confirmation message
	public void orderConfirmationMessage() {
		System.out.println("Your order has been dispatched, and will arrive just as fast as the pony can get there! "+driver.findElement(lblConfirmationMessage).getText());
	}
	
	// Confirmation graphic
	public void confirmationGraphic() {
		WebElement image = driver.findElement(imgConfirmation);
		if(image.isDisplayed()) {
			System.out.println("PASS: Image is displayed");
		}else {
			System.out.println("FAIL: Image is not displayed");
		}
	}
	
	// Back Home button
	public void backHomeButton() {
		WebElement backHomebtn = driver.findElement(btnBackHome);
		backHomebtn.click();
	}
	
}
