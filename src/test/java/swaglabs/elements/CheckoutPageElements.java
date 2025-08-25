package swaglabs.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPageElements {
	WebDriver driver;
	// ---------- Constructor ----------
    public CheckoutPageElements(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
 // Sidebar / Header
    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuBtn;

    @FindBy(id = "shopping_cart_container")
    private WebElement cartIcon;

    @FindBy(className = "title")
    private WebElement pageTitle;

    // Form fields
    @FindBy(id = "first-name")
    private WebElement firstNameInput;

    @FindBy(id = "last-name")
    private WebElement lastNameInput;

    @FindBy(id = "postal-code")
    private WebElement postalCodeInput;

    // Buttons
    @FindBy(id = "cancel")
    private WebElement cancelBtn;

    @FindBy(id = "continue")
    private WebElement continueBtn;

    // Error message
    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;
    
    // ---- Page Title ----
    public boolean isPageTitleDisplayed() {
        return pageTitle.isDisplayed();
    }

    // ---- Menu Button ----
    public boolean isMenuBtnDisplayed() {
        return menuBtn.isDisplayed();
    }

    public boolean isMenuBtnEnabled() {
        return menuBtn.isEnabled();
    }

    public void clickMenuBtn() {
        menuBtn.click();
    }

    // ---- Cart Icon ----
    public boolean isCartIconDisplayed() {
        return cartIcon.isDisplayed();
    }

    // ---- First Name ----
    public boolean isFirstNameDisplayed() {
        return firstNameInput.isDisplayed();
    }

    public boolean isFirstNameEnabled() {
        return firstNameInput.isEnabled();
    }

    public void enterFirstName(String fname) {
        firstNameInput.clear();
        firstNameInput.sendKeys(fname);
    }

    // ---- Last Name ----
    public boolean isLastNameDisplayed() {
        return lastNameInput.isDisplayed();
    }

    public boolean isLastNameEnabled() {
        return lastNameInput.isEnabled();
    }

    public void enterLastName(String lname) {
        lastNameInput.clear();
        lastNameInput.sendKeys(lname);
    }

    // ---- Postal Code ----
    public boolean isPostalCodeDisplayed() {
        return postalCodeInput.isDisplayed();
    }

    public boolean isPostalCodeEnabled() {
        return postalCodeInput.isEnabled();
    }

    public void enterPostalCode(String code) {
        postalCodeInput.clear();
        postalCodeInput.sendKeys(code);
    }

    // ---- Cancel Button ----
    public boolean isCancelBtnDisplayed() {
        return cancelBtn.isDisplayed();
    }

    public boolean isCancelBtnEnabled() {
        return cancelBtn.isEnabled();
    }

    public void clickCancelBtn() {
        cancelBtn.click();
    }

    // ---- Continue Button ----
    public boolean isContinueBtnDisplayed() {
        return continueBtn.isDisplayed();
    }

    public boolean isContinueBtnEnabled() {
        return continueBtn.isEnabled();
    }

    public void clickContinueBtn() {
        continueBtn.click();
    }

    // ---- Error Message ----
    public boolean isErrorMessageDisplayed() {
        return errorMessage.isDisplayed();
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }

}
