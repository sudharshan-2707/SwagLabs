package swaglabs.elements;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageElements {
    
    WebDriver driver;

    // Locate username field
    @FindBy(id = "user-name")
    WebElement username;

    // Locate password field
    @FindBy(name = "password")
    WebElement password;

    // Locate login button
    @FindBy(xpath = "//input[@value='Login']")
    WebElement loginBtn;
    
 // Locate Title 
    @FindBy(xpath = "//*[@id='root']/div/div[1]")
    WebElement title;
    
    // Constructor
    public LoginPageElements(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); // Initialize @FindBy elements
    }
    public boolean pageTitle() {
    	return title.isDisplayed();
    }
    
    // Actions
    public  void enterUsername(String uname) {
        username.sendKeys(uname);
    }
    
    public boolean userName() {
    	return username.isDisplayed();
    }

    public void enterPassword(String pwd) {
        password.sendKeys(pwd);
    }
    public boolean passWord() {
    	return password.isDisplayed();
    }
    public void clickLogin() {
        loginBtn.click();
    }
    
    public boolean loginButton() {
    	return loginBtn.isDisplayed();
    }
    
}
