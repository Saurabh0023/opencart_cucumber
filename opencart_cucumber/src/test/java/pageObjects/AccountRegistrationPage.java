package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AccountRegistrationPage extends BasePage {
	
	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']") 
	WebElement txtFirstname;

	@FindBy(xpath="//input[@id='input-lastname']") 
	WebElement txtLasttname;

	@FindBy(xpath="//input[@id='input-email']") 
	WebElement txtEmail;

	@FindBy(xpath="//input[@id='input-password']") 
	WebElement txtPassword;

	@FindBy(xpath="//input[@name='agree']")  
	WebElement chkdPolicy;

	@FindBy(xpath="//button[normalize-space()='Continue']") 
	WebElement btnContinue;

	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;

	// ------------ Actions ----------------

	public void setFirstName(String fname) {
		txtFirstname.sendKeys(fname);
	}

	public void setLastName(String lname) {
		txtLasttname.sendKeys(lname);
	}

	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}

	public void setPassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}

	public void setPrivacyPolicy() throws Exception {
	    try {
	        // Wait until checkbox is present and clickable
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        wait.until(ExpectedConditions.elementToBeClickable(chkdPolicy));

	        // Scroll into view using JS
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", chkdPolicy);
	        Thread.sleep(500); // small pause to let scrolling finish

	        // Try normal click
	        try {
	            chkdPolicy.click();
	        } catch (ElementClickInterceptedException e) {
	            // fallback: JS click
	            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", chkdPolicy);
	        }

	    } catch (Exception e) {
	        System.out.println("Privacy Policy checkbox could not be clicked: " + e.getMessage());
	        throw e;  // fail the test if checkbox cannot be clicked
	    }
	}


	public void clickContinue() {
	
			btnContinue.click();  // normal click
	}

	public String getConfirmationMsg() {
		try {
			return (msgConfirmation.getText());
		} catch (Exception e) {
			return (e.getMessage());
		}
	}
}
