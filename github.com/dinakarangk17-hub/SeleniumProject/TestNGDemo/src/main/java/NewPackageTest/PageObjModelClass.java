package NewPackageTest;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class PageObjModelClass {
	WebDriver driver;
	@FindBy(xpath="//input[@placeholder='Username']")
	WebElement username;
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement password;
	@FindBy(xpath="//button[@type='submit']")
	WebElement login;
	
	public PageObjModelClass(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void Enterusername(String userNameValue) {
		username.sendKeys(userNameValue);
	}
	public void EnterPassword(String passwordValue) {
		password.sendKeys(passwordValue);
	}
	public void SubmitLogin() {
		login.click();
	}
}
