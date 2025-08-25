package swaglabs.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SidebarElements {
    
    WebDriver driver;
    
    // Sidebar open button (hamburger menu)
    @FindBy(id = "react-burger-menu-btn")
    private WebElement openBtn;
    
    // Sidebar close button (X)
    @FindBy(id = "react-burger-cross-btn")
    private WebElement closeBtn;
    
    // Sidebar menu items - using correct link IDs from saucedemo.com
    @FindBy(linkText = "All Items")
    private WebElement allItems;
    
    @FindBy(linkText = "About")
    private WebElement about;
    
    @FindBy(linkText = "Logout")
    private WebElement logout;
    
    @FindBy(linkText = "Reset App State")
    private WebElement reset;
    
    // Alternative locators using IDs (if linkText doesn't work)
    @FindBy(id = "inventory_sidebar_link")
    private WebElement allItemsById;
    
    @FindBy(id = "about_sidebar_link")
    private WebElement aboutById;
    
    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutById;
    
    @FindBy(id = "reset_sidebar_link")
    private WebElement resetById;
    
    // Constructor
    public SidebarElements(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    // Open button methods
    public boolean isOpenBtnDisplayed() {
        try {
            return openBtn.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isOpenBtnEnabled() {
        try {
            return openBtn.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }
    
    public void clickOpenBtn() {
        openBtn.click();
    }
    
    // Close button methods
    public boolean isCloseBtnDisplayed() {
        try {
            return closeBtn.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isCloseBtnEnabled() {
        try {
            return closeBtn.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }
    
    public void clickCloseBtn() {
        closeBtn.click();
    }
    
    // All Items methods - try linkText first, then ID
    public boolean isAllItemsDisplayed() {
        try {
            return allItems.isDisplayed();
        } catch (Exception e) {
            try {
                return allItemsById.isDisplayed();
            } catch (Exception ex) {
                return false;
            }
        }
    }
    
    public boolean isAllItemsEnabled() {
        try {
            return allItems.isEnabled();
        } catch (Exception e) {
            try {
                return allItemsById.isEnabled();
            } catch (Exception ex) {
                return false;
            }
        }
    }
    
    public void clickAllItems() {
        try {
            allItems.click();
        } catch (Exception e) {
            allItemsById.click();
        }
    }
    
    // About methods - try linkText first, then ID
    public boolean isAboutDisplayed() {
        try {
            return about.isDisplayed();
        } catch (Exception e) {
            try {
                return aboutById.isDisplayed();
            } catch (Exception ex) {
                return false;
            }
        }
    }
    
    public boolean isAboutEnabled() {
        try {
            return about.isEnabled();
        } catch (Exception e) {
            try {
                return aboutById.isEnabled();
            } catch (Exception ex) {
                return false;
            }
        }
    }
    
    public void clickAbout() {
        try {
            about.click();
        } catch (Exception e) {
            aboutById.click();
        }
    }
    
    // Logout methods - try linkText first, then ID
    public boolean isLogoutDisplayed() {
        try {
            return logout.isDisplayed();
        } catch (Exception e) {
            try {
                return logoutById.isDisplayed();
            } catch (Exception ex) {
                return false;
            }
        }
    }
    
    public boolean isLogoutEnabled() {
        try {
            return logout.isEnabled();
        } catch (Exception e) {
            try {
                return logoutById.isEnabled();
            } catch (Exception ex) {
                return false;
            }
        }
    }
    
    public void clickLogout() {
        try {
            logout.click();
        } catch (Exception e) {
            logoutById.click();
        }
    }
    
    // Reset methods - try linkText first, then ID
    public boolean isResetDisplayed() {
        try {
            return reset.isDisplayed();
        } catch (Exception e) {
            try {
                return resetById.isDisplayed();
            } catch (Exception ex) {
                return false;
            }
        }
    }
    
    public boolean isResetEnabled() {
        try {
            return reset.isEnabled();
        } catch (Exception e) {
            try {
                return resetById.isEnabled();
            } catch (Exception ex) {
                return false;
            }
        }
    }
    
    public void clickReset() {
        try {
            reset.click();
        } catch (Exception e) {
            resetById.click();
        }
    }
}