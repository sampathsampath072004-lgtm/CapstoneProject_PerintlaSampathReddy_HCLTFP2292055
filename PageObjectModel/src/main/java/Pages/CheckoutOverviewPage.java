package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckoutOverviewPage {
	
	private WebDriver driver;
	
	public CheckoutOverviewPage(WebDriver driver) {
		this.driver = driver;
	}
	
	private By lblOverviewTitle = By.xpath("//span[@class='title']");
	private By lblItemNames = By.xpath("//div[@class='cart_list']//div[@class='cart_item']//div[@data-test='inventory-item-name']");
	private By lblItemPrices = By.xpath("//div[@class='inventory_item_price']");
	private By lblPaymentInformation = By.xpath("//div[normalize-space()='Payment Information:']");
	private By lblShippingInformation = By.xpath("//div[normalize-space()='Shipping Information:']");
	private By lblItemTotal = By.xpath("//div[@class='summary_subtotal_label']");
	private By lblTax = By.xpath("//div[@class='summary_tax_label']");
	private By lblTotalPrice = By.xpath("//div[@class='summary_total_label']");
	private By btnFinish = By.xpath("//button[@id='finish']");
	private By btnCancel = By.xpath("//button[@id='cancel']");
	
	//Names of products
	public void productNames() {
		List<WebElement> names = driver.findElements(lblItemNames);
		for(WebElement nm:names) {
			System.out.println("Names of each product "+nm.getText());
		}
	}
	
	//prices
	public void productPrices() {
		List<WebElement> prices = driver.findElements(lblItemPrices);
		for(WebElement pr:prices) {
			System.out.println("Prices of each product "+pr.getText());
		}
	}
	
	//paymentInformation
	public void paymentInformation() {
		System.out.println(driver.findElement(lblPaymentInformation).getText());
		System.out.println(driver.findElement(By.xpath("//div[normalize-space()='SauceCard #31337']")));
	}
	
	//Shipping information
	public void  shippingInformation() {
		System.out.println(driver.findElement(lblShippingInformation).getText());
		System.out.println(driver.findElement(By.xpath("//div[normalize-space()='Free Pony Express Delivery!']")).getText());
	}
	
	//Pricetotal
	public void priceTotal() {
		System.out.println("Item Total price $"+driver.findElement(lblItemTotal).getText());
	}
	
	//Tax amount
	public void taxAmount() {
		System.out.println("Tax amount: $"+driver.findElement(lblTax).getText());
	}
	
	// Final total
	public void finalTotal() {
		System.out.println("Total amount to be paid : $"+driver.findElement(lblTotalPrice).getText());
	}
	
	// Finish order button
	public void finishOrderButton() {
		driver.findElement(btnFinish).click();
	}
	
	// Cancel button
	public void cancelButton() {
		driver.findElement(btnCancel).click();
	}
	
}
