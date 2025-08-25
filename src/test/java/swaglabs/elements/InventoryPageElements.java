package swaglabs.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InventoryPageElements {

    WebDriver driver;

    // ---------- HEADER ----------
    @FindBy(className = "app_logo")
    private WebElement swagLabsLogo;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuBtn;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartBtn;

    // ---------- SORT DROPDOWN ----------
    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    // ---------- PRODUCTS ----------
    // Sauce Labs Backpack
    @FindBy(id = "item_4_title_link")
    private WebElement backpackTitle;

    @FindBy(xpath = "//a[@id='item_4_title_link']/div")
    private WebElement backpackName;

    @FindBy(xpath = "//div[@class='inventory_item'][1]//div[@class='inventory_item_desc']")
    private WebElement backpackDescription;

    @FindBy(xpath = "//div[@class='inventory_item'][1]//div[@class='inventory_item_price']")
    private WebElement backpackCost;

    @FindBy(xpath = "//div[@class='inventory_item'][1]//img")
    private WebElement backpackImage;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    private WebElement backpackAddToCart;
    
    @FindBy(id = "remove-sauce-labs-backpack")
    private WebElement backpackRemove;
    
    // Sauce Labs Bike Light
    @FindBy(id = "item_0_title_link")
    private WebElement bikeLightTitle;

    @FindBy(xpath = "//a[@id='item_0_title_link']/div")
    private WebElement bikeLightName;

    @FindBy(xpath = "//div[@class='inventory_item'][2]//div[@class='inventory_item_desc']")
    private WebElement bikeLightDescription;

    @FindBy(xpath = "//div[@class='inventory_item'][2]//div[@class='inventory_item_price']")
    private WebElement bikeLightCost;

    @FindBy(xpath = "//div[@class='inventory_item'][2]//img")
    private WebElement bikeLightImage;

    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
    private WebElement bikeLightAddToCart;
    
    @FindBy(id = "remove-sauce-labs-bike-light")
    private WebElement bikeLightRemove;

    // Sauce Labs Bolt T-Shirt
    @FindBy(id = "item_1_title_link")
    private WebElement boltShirtTitle;

    @FindBy(xpath = "//a[@id='item_1_title_link']/div")
    private WebElement boltShirtName;

    @FindBy(xpath = "//div[@class='inventory_item'][3]//div[@class='inventory_item_desc']")
    private WebElement boltShirtDescription;

    @FindBy(xpath = "//div[@class='inventory_item'][3]//div[@class='inventory_item_price']")
    private WebElement boltShirtCost;

    @FindBy(xpath = "//div[@class='inventory_item'][3]//img")
    private WebElement boltShirtImage;

    @FindBy(id = "add-to-cart-sauce-labs-bolt-t-shirt")
    private WebElement boltShirtAddToCart;
    
    @FindBy(id = "remove-sauce-labs-bolt-t-shirt")
    private WebElement boltShirtRemove;

    // Sauce Labs Fleece Jacket
    @FindBy(id = "item_5_title_link")
    private WebElement fleeceJacketTitle;

    @FindBy(xpath = "//a[@id='item_5_title_link']/div")
    private WebElement fleeceJacketName;

    @FindBy(xpath = "//div[@class='inventory_item'][4]//div[@class='inventory_item_desc']")
    private WebElement fleeceJacketDescription;

    @FindBy(xpath = "//div[@class='inventory_item'][4]//div[@class='inventory_item_price']")
    private WebElement fleeceJacketCost;

    @FindBy(xpath = "//div[@class='inventory_item'][4]//img")
    private WebElement fleeceJacketImage;

    @FindBy(id = "add-to-cart-sauce-labs-fleece-jacket")
    private WebElement fleeceJacketAddToCart;
    
    @FindBy(id = "remove-sauce-labs-fleece-jacket")
    private WebElement fleeceJacketRemove;

    // Sauce Labs Onesie
    @FindBy(id = "item_2_title_link")
    private WebElement onesieTitle;

    @FindBy(xpath = "//a[@id='item_2_title_link']/div")
    private WebElement onesieName;

    @FindBy(xpath = "//div[@class='inventory_item'][5]//div[@class='inventory_item_desc']")
    private WebElement onesieDescription;

    @FindBy(xpath = "//div[@class='inventory_item'][5]//div[@class='inventory_item_price']")
    private WebElement onesieCost;

    @FindBy(xpath = "//div[@class='inventory_item'][5]//img")
    private WebElement onesieImage;

    @FindBy(id = "add-to-cart-sauce-labs-onesie")
    private WebElement onesieAddToCart;
    
    @FindBy(id = "remove-sauce-labs-onesie")
    private WebElement onesieRemove;

    // Test.allTheThings() T-Shirt (Red)
    @FindBy(id = "item_3_title_link")
    private WebElement redShirtTitle;

    @FindBy(xpath = "//a[@id='item_3_title_link']/div")
    private WebElement redShirtName;

    @FindBy(xpath = "//div[@class='inventory_item'][6]//div[@class='inventory_item_desc']")
    private WebElement redShirtDescription;

    @FindBy(xpath = "//div[@class='inventory_item'][6]//div[@class='inventory_item_price']")
    private WebElement redShirtCost;

    @FindBy(xpath = "//div[@class='inventory_item'][6]//img")
    private WebElement redShirtImage;

    @FindBy(id = "add-to-cart-test.allthethings()-t-shirt-(red)")
    private WebElement redShirtAddToCart;
    
    @FindBy(id = "remove-test.allthethings()-t-shirt-(red)")
    private WebElement redShirtRemove;

    // ---------- FOOTER ----------
    @FindBy(className = "social_twitter")
    private WebElement twitterLink;

    @FindBy(className = "social_facebook")
    private WebElement facebookLink;

    @FindBy(className = "social_linkedin")
    private WebElement linkedinLink;

    @FindBy(className = "footer_copy")
    private WebElement footerText;

    // ---------- Constructor ----------
    public InventoryPageElements(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ---------- HEADER Methods ----------
    public boolean isSwagLabsLogoDisplayed() { return swagLabsLogo.isDisplayed(); }

    public boolean isMenuBtnDisplayed() { return menuBtn.isDisplayed(); }
    public boolean isMenuBtnEnabled() { return menuBtn.isEnabled(); }
    public void clickMenuBtn() { menuBtn.click(); }

    public boolean isCartBtnDisplayed() { return cartBtn.isDisplayed(); }
    public boolean isCartBtnEnabled() { return cartBtn.isEnabled(); }
    public void clickCartBtn() { cartBtn.click(); }

    // ---------- SORT Methods ----------
    public boolean isSortDropdownDisplayed() { return sortDropdown.isDisplayed(); }
    public boolean isSortDropdownEnabled() { return sortDropdown.isEnabled(); }
    public void clickSortDropdown() { sortDropdown.click(); }

    // ---------- PRODUCT Methods ----------
    // Backpack
    public boolean isBackpackDisplayed() { return backpackTitle.isDisplayed(); }
    public String getBackpackName() { return backpackName.getText(); }
    public boolean isBackpackNameDisplayed() { return backpackName.isDisplayed(); }
    public String getBackpackDescription() { return backpackDescription.getText(); }
    public boolean isBackpackDescriptionDisplayed() { return backpackDescription.isDisplayed(); }
    public String getBackpackCost() { return backpackCost.getText(); }
    public boolean isBackpackCostDisplayed() { return backpackCost.isDisplayed(); }
    public boolean isBackpackImageDisplayed() { return backpackImage.isDisplayed(); }
    public boolean isBackpackAddToCartDisplayed() { return backpackAddToCart.isDisplayed(); }
    public boolean isBackpackAddToCartEnabled() { return backpackAddToCart.isEnabled(); }
    public void clickBackpackAddToCart() { backpackAddToCart.click(); }
    public boolean isBackpackRemoveDisplayed() { return backpackRemove.isDisplayed(); }
    public boolean isBackpackRemoveEnabled() { return backpackRemove.isEnabled(); }
    public void clickBackpackRemove() { backpackRemove.click(); }

    // Bike Light
    public boolean isBikeLightDisplayed() { return bikeLightTitle.isDisplayed(); }
    public String getBikeLightName() { return bikeLightName.getText(); }
    public boolean isBikeLightNameDisplayed() { return bikeLightName.isDisplayed(); }
    public String getBikeLightDescription() { return bikeLightDescription.getText(); }
    public boolean isBikeLightDescriptionDisplayed() { return bikeLightDescription.isDisplayed(); }
    public String getBikeLightCost() { return bikeLightCost.getText(); }
    public boolean isBikeLightCostDisplayed() { return bikeLightCost.isDisplayed(); }
    public boolean isBikeLightImageDisplayed() { return bikeLightImage.isDisplayed(); }
    public boolean isBikeLightAddToCartDisplayed() { return bikeLightAddToCart.isDisplayed(); }
    public boolean isBikeLightAddToCartEnabled() { return bikeLightAddToCart.isEnabled(); }
    public void clickBikeLightAddToCart() { bikeLightAddToCart.click(); }
    public boolean isBikeLightRemoveDisplayed() { return bikeLightRemove.isDisplayed(); }
    public boolean isBikeLightRemoveEnabled() { return bikeLightRemove.isEnabled(); }
    public void clickBikeLightRemove() { bikeLightRemove.click(); }

    // Bolt T-Shirt
    public boolean isBoltShirtDisplayed() { return boltShirtTitle.isDisplayed(); }
    public String getBoltShirtName() { return boltShirtName.getText(); }
    public boolean isBoltShirtNameDisplayed() { return boltShirtName.isDisplayed(); }
    public String getBoltShirtDescription() { return boltShirtDescription.getText(); }
    public boolean isBoltShirtDescriptionDisplayed() { return boltShirtDescription.isDisplayed(); }
    public String getBoltShirtCost() { return boltShirtCost.getText(); }
    public boolean isBoltShirtCostDisplayed() { return boltShirtCost.isDisplayed(); }
    public boolean isBoltShirtImageDisplayed() { return boltShirtImage.isDisplayed(); }
    public boolean isBoltShirtAddToCartDisplayed() { return boltShirtAddToCart.isDisplayed(); }
    public boolean isBoltShirtAddToCartEnabled() { return boltShirtAddToCart.isEnabled(); }
    public void clickBoltShirtAddToCart() { boltShirtAddToCart.click(); }
    public boolean isBoltShirtRemoveDisplayed() { return boltShirtRemove.isDisplayed(); }
    public boolean isBoltShirtRemoveEnabled() { return boltShirtRemove.isEnabled(); }
    public void clickBoltShirtRemove() { boltShirtRemove.click(); }

    // Fleece Jacket
    public boolean isFleeceJacketDisplayed() { return fleeceJacketTitle.isDisplayed(); }
    public String getFleeceJacketName() { return fleeceJacketName.getText(); }
    public boolean isFleeceJacketNameDisplayed() { return fleeceJacketName.isDisplayed(); }
    public String getFleeceJacketDescription() { return fleeceJacketDescription.getText(); }
    public boolean isFleeceJacketDescriptionDisplayed() { return fleeceJacketDescription.isDisplayed(); }
    public String getFleeceJacketCost() { return fleeceJacketCost.getText(); }
    public boolean isFleeceJacketCostDisplayed() { return fleeceJacketCost.isDisplayed(); }
    public boolean isFleeceJacketImageDisplayed() { return fleeceJacketImage.isDisplayed(); }
    public boolean isFleeceJacketAddToCartDisplayed() { return fleeceJacketAddToCart.isDisplayed(); }
    public boolean isFleeceJacketAddToCartEnabled() { return fleeceJacketAddToCart.isEnabled(); }
    public void clickFleeceJacketAddToCart() { fleeceJacketAddToCart.click(); }
    public boolean isFleeceJacketRemoveDisplayed() { return fleeceJacketRemove.isDisplayed(); }
    public boolean isFleeceJacketRemoveEnabled() { return fleeceJacketRemove.isEnabled(); }
    public void clickFleeceJacketRemove() { fleeceJacketRemove.click(); }

    // Onesie
    public boolean isOnesieDisplayed() { return onesieTitle.isDisplayed(); }
    public String getOnesieName() { return onesieName.getText(); }
    public boolean isOnesieNameDisplayed() { return onesieName.isDisplayed(); }
    public String getOnesieDescription() { return onesieDescription.getText(); }
    public boolean isOnesieDescriptionDisplayed() { return onesieDescription.isDisplayed(); }
    public String getOnesieCost() { return onesieCost.getText(); }
    public boolean isOnesieCostDisplayed() { return onesieCost.isDisplayed(); }
    public boolean isOnesieImageDisplayed() { return onesieImage.isDisplayed(); }
    public boolean isOnesieAddToCartDisplayed() { return onesieAddToCart.isDisplayed(); }
    public boolean isOnesieAddToCartEnabled() { return onesieAddToCart.isEnabled(); }
    public void clickOnesieAddToCart() { onesieAddToCart.click(); }
    public boolean isOnesieRemoveDisplayed() { return onesieRemove.isDisplayed(); }
    public boolean isOnesieRemoveEnabled() { return onesieRemove.isEnabled(); }
    public void clickOnesieRemove() { onesieRemove.click(); }


    // Red T-Shirt
    public boolean isRedShirtDisplayed() { return redShirtTitle.isDisplayed(); }
    public String getRedShirtName() { return redShirtName.getText(); }
    public boolean isRedShirtNameDisplayed() { return redShirtName.isDisplayed(); }
    public String getRedShirtDescription() { return redShirtDescription.getText(); }
    public boolean isRedShirtDescriptionDisplayed() { return redShirtDescription.isDisplayed(); }
    public String getRedShirtCost() { return redShirtCost.getText(); }
    public boolean isRedShirtCostDisplayed() { return redShirtCost.isDisplayed(); }
    public boolean isRedShirtImageDisplayed() { return redShirtImage.isDisplayed(); }
    public boolean isRedShirtAddToCartDisplayed() { return redShirtAddToCart.isDisplayed(); }
    public boolean isRedShirtAddToCartEnabled() { return redShirtAddToCart.isEnabled(); }
    public void clickRedShirtAddToCart() { redShirtAddToCart.click(); }
    public boolean isRedShirtRemoveDisplayed() { return redShirtRemove.isDisplayed(); }
    public boolean isRedShirtRemoveEnabled() { return redShirtRemove.isEnabled(); }
    public void clickRedShirtRemove() { redShirtRemove.click(); }

    // ---------- FOOTER Methods ----------
    public boolean isTwitterDisplayed() { return twitterLink.isDisplayed(); }
    public void clickTwitter() { twitterLink.click(); }

    public boolean isFacebookDisplayed() { return facebookLink.isDisplayed(); }
    public void clickFacebook() { facebookLink.click(); }

    public boolean isLinkedInDisplayed() { return linkedinLink.isDisplayed(); }
    public void clickLinkedIn() { linkedinLink.click(); }

    public boolean isFooterTextDisplayed() { return footerText.isDisplayed(); }

}
