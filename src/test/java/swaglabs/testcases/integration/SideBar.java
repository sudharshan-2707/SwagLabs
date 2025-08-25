package swaglabs.testcases.integration;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import swaglabs.common.BrowserFactory;
import swaglabs.common.DBManager;
import swaglabs.common.ExtentManager;
import swaglabs.common.ImplicitWaitUtil;
import swaglabs.common.ScreenshotUtil;
import swaglabs.elements.InventoryPageElements;
import swaglabs.elements.LoginPageElements;
import swaglabs.elements.SidebarElements;

public class SideBar {
    LoginPageElements login;
    SidebarElements sidebar;
    ExtentReports extent;
    ExtentTest test;
    
    @BeforeSuite
    @Parameters("browser")
    public void driverSetup(String browser) {
        ExtentManager.setBrowserName(browser);
        DBManager.initDB();
        extent = ExtentManager.getInstance("SideBar");
        BrowserFactory.driverSetup(browser);
        BrowserFactory.driver.manage().window().maximize();
    }
    
    @BeforeClass
    public void verifyPageOpen() {
        BrowserFactory.driver.get("https://www.saucedemo.com/");
        login = new LoginPageElements(BrowserFactory.driver); 
        sidebar = new SidebarElements(BrowserFactory.driver); // Initialize sidebar elements
        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();
        
        // Apply implicit wait
        ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);
    }
    
    // Test Case 1: Verify sidebar open button visibility and functionality
    @Test(priority = 1)
    public void ITC_01_VerifyOpenButtonDisplayAndFunctionality() {
        test = extent.createTest("ITC_01_VerifyOpenButtonDisplayAndFunctionality - Verify Sidebar Open Button");
        try {
            boolean openBtn_visible = sidebar.isOpenBtnDisplayed();
            boolean openBtn_enabled = sidebar.isOpenBtnEnabled();
            
            Assert.assertTrue(openBtn_visible && openBtn_enabled, "Sidebar open button is not visible or enabled");
            
            // Click to open sidebar
            sidebar.clickOpenBtn();
            Thread.sleep(2000); // Wait for sidebar to open
            
            test.pass("✅ Sidebar open button is displayed and functional");
            DBManager.insertSidebarTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertSidebarTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("sidebar", "ITC_01_OpenButton");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    // Test Case 2: Verify sidebar close button visibility and functionality
    @Test(priority = 2, dependsOnMethods = "ITC_01_VerifyOpenButtonDisplayAndFunctionality")
    public void ITC_02_VerifyCloseButtonDisplayAndFunctionality() {
        test = extent.createTest("ITC_02_VerifyCloseButtonDisplayAndFunctionality - Verify Sidebar Close Button");
        try {
            boolean closeBtn_visible = sidebar.isCloseBtnDisplayed();
            boolean closeBtn_enabled = sidebar.isCloseBtnEnabled();
            
            Assert.assertTrue(closeBtn_visible && closeBtn_enabled, "Sidebar close button is not visible or enabled");
            
            // Click to close sidebar
            sidebar.clickCloseBtn();
            Thread.sleep(2000); // Wait for sidebar to close
            
            test.pass("✅ Sidebar close button is displayed and functional");
            DBManager.insertSidebarTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertSidebarTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("sidebar", "ITC_02_CloseButton");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    // Test Case 3: Verify All Items link visibility and functionality
    @Test(priority = 3)
    public void ITC_03_VerifyAllItemsLinkFunctionality() {
        test = extent.createTest("ITC_03_VerifyAllItemsLinkFunctionality - Verify All Items Navigation");
        try {
            // Open sidebar first
            sidebar.clickOpenBtn();
            Thread.sleep(2000);
            
            boolean allItems_visible = sidebar.isAllItemsDisplayed();
            boolean allItems_enabled = sidebar.isAllItemsEnabled();
            
            Assert.assertTrue(allItems_visible && allItems_enabled, "All Items link is not visible or enabled");
            
            // Click All Items link
            sidebar.clickAllItems();
            Thread.sleep(2000);
            
            // Verify navigation to inventory page
            String currentUrl = BrowserFactory.driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("inventory.html"), "Navigation to inventory page failed");
            
            test.pass("✅ All Items link is displayed and navigates correctly");
            DBManager.insertSidebarTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
            ScreenshotUtil.takeScreenshot("sidebar", "ITC_03_AllItems");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
            DBManager.insertSidebarTestDetails(test.getModel().getName(), "Failed");
        }
    }
    
    // Test Case 4: Verify About link visibility and functionality
    @Test(priority = 4)
    public void ITC_04_VerifyAboutLinkFunctionality() {
        test = extent.createTest("ITC_04_VerifyAboutLinkFunctionality - Verify About Link Navigation");
        try {
            // Ensure we're on inventory page
            BrowserFactory.driver.get("https://www.saucedemo.com/inventory.html");
            Thread.sleep(2000);
            
            // Open sidebar first
            sidebar.clickOpenBtn();
            Thread.sleep(3000);
            
            boolean about_visible = sidebar.isAboutDisplayed();
            boolean about_enabled = sidebar.isAboutEnabled();
            
            Assert.assertTrue(about_visible, "About link is not visible");
            Assert.assertTrue(about_enabled, "About link is not enabled");
            
            // Store current window handle
            String originalWindow = BrowserFactory.driver.getWindowHandle();
            int originalWindowCount = BrowserFactory.driver.getWindowHandles().size();
            
            // Click About link
            sidebar.clickAbout();
            Thread.sleep(5000);
            
            // Check if new window/tab opened
            int newWindowCount = BrowserFactory.driver.getWindowHandles().size();
            
            if (newWindowCount > originalWindowCount) {
                // New tab opened - switch to it
                for (String windowHandle : BrowserFactory.driver.getWindowHandles()) {
                    if (!windowHandle.equals(originalWindow)) {
                        BrowserFactory.driver.switchTo().window(windowHandle);
                        break;
                    }
                }
                
                String currentUrl = BrowserFactory.driver.getCurrentUrl();
                Assert.assertTrue(currentUrl.contains("saucelabs.com"), "About link navigation failed. Current URL: " + currentUrl);
                
                // Close new tab and switch back
                BrowserFactory.driver.close();
                BrowserFactory.driver.switchTo().window(originalWindow);
            } else {
                // Same window navigation
                String currentUrl = BrowserFactory.driver.getCurrentUrl();
                Assert.assertTrue(currentUrl.contains("saucelabs.com"), "About link navigation failed. Current URL: " + currentUrl);
                
                // Navigate back to inventory page
                BrowserFactory.driver.get("https://www.saucedemo.com/inventory.html");
                Thread.sleep(2000);
            }
            
            test.pass("✅ About link is displayed and navigates correctly");
            DBManager.insertSidebarTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertSidebarTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("sidebar", "ITC_04_About");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    // Test Case 5: Verify Logout functionality
    @Test(priority = 5)
    public void ITC_05_VerifyLogoutFunctionality() {
        test = extent.createTest("ITC_05_VerifyLogoutFunctionality - Verify Logout Navigation");
        try {
            // Open sidebar first
            sidebar.clickOpenBtn();
            Thread.sleep(2000);
            
            boolean logout_visible = sidebar.isLogoutDisplayed();
            boolean logout_enabled = sidebar.isLogoutEnabled();
            
            Assert.assertTrue(logout_visible && logout_enabled, "Logout link is not visible or enabled");
            
            // Click Logout link
            sidebar.clickLogout();
            Thread.sleep(2000);
            
            // Verify navigation back to login page
            String currentUrl = BrowserFactory.driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("index.html") || currentUrl.endsWith("saucedemo.com/"), 
                            "Logout navigation failed");
            
            test.pass("✅ Logout link is displayed and functions correctly");
            DBManager.insertSidebarTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertSidebarTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("sidebar", "ITC_05_Logout");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    // Test Case 6: Verify Reset App State functionality
    @Test(priority = 6)
    public void ITC_06_VerifyResetAppStateFunctionality() {
        test = extent.createTest("ITC_06_VerifyResetAppStateFunctionality - Verify Reset App State Clears Cart");
        try {
            // Login again after logout test
            BrowserFactory.driver.get("https://www.saucedemo.com/");
            login.enterUsername("standard_user");
            login.enterPassword("secret_sauce");
            login.clickLogin();
            Thread.sleep(2000);
            
            // Navigate to inventory page if not already there
            BrowserFactory.driver.get("https://www.saucedemo.com/inventory.html");
            Thread.sleep(2000);
            
            // Initialize inventory page elements
            InventoryPageElements inventory = new InventoryPageElements(BrowserFactory.driver);
            
            // Step 1: Add Sauce Labs Backpack to cart
            Assert.assertTrue(inventory.isBackpackAddToCartDisplayed() && inventory.isBackpackAddToCartEnabled(), 
                            "Backpack Add to Cart button is not displayed or enabled");
            inventory.clickBackpackAddToCart();
            Thread.sleep(1000);
            
            // Step 2: Verify cart badge shows "1"
            WebElement cartBadge = BrowserFactory.driver.findElement(By.className("shopping_cart_badge"));
            String cartCount = cartBadge.getText();
            Assert.assertEquals(cartCount, "1", "Cart count is not 1 after adding backpack to cart");
            
            // Step 3: Verify "Add to cart" button changed to "Remove" for backpack
            Assert.assertTrue(inventory.isBackpackRemoveDisplayed() && inventory.isBackpackRemoveEnabled(), 
                            "Backpack Remove button is not displayed or enabled after adding to cart");
            
            // Step 4: Open sidebar and verify reset button
            sidebar.clickOpenBtn();
            Thread.sleep(2000);
            
            boolean reset_visible = sidebar.isResetDisplayed();
            boolean reset_enabled = sidebar.isResetEnabled();
            Assert.assertTrue(reset_visible && reset_enabled, "Reset App State link is not visible or enabled");
            
            // Step 5: Click Reset App State
            sidebar.clickReset();
            Thread.sleep(2000);
            
            // Close sidebar to see the inventory page
            sidebar.clickCloseBtn();
            Thread.sleep(1000);
            
            // Step 6: Verify cart is empty (cart badge should not be visible)
            List<WebElement> cartBadgeElements = BrowserFactory.driver.findElements(By.className("shopping_cart_badge"));
            Assert.assertTrue(cartBadgeElements.isEmpty(), "Cart badge is still visible after reset - cart was not cleared");
            
            // Step 7: Verify backpack "Remove" button changed back to "Add to cart"
            Assert.assertTrue(inventory.isBackpackAddToCartDisplayed() && inventory.isBackpackAddToCartEnabled(), 
                            "Backpack Add to Cart button is not displayed or enabled after reset");
            
            // Step 8: Verify Remove button is no longer visible for backpack
            try {
                boolean removeStillVisible = inventory.isBackpackRemoveDisplayed();
                Assert.assertFalse(removeStillVisible, "Backpack Remove button is still visible after reset");
            } catch (Exception e) {
                // This is expected - Remove button should not be present after reset
                test.info("✓ Backpack Remove button is not present after reset (as expected)");
            }
            
            // Step 9: Verify all other products also have Add to Cart buttons (not Remove)
            Assert.assertTrue(inventory.isBikeLightAddToCartDisplayed(), "Bike Light Add to Cart not displayed after reset");
            Assert.assertTrue(inventory.isBoltShirtAddToCartDisplayed(), "Bolt Shirt Add to Cart not displayed after reset");
            Assert.assertTrue(inventory.isFleeceJacketAddToCartDisplayed(), "Fleece Jacket Add to Cart not displayed after reset");
            Assert.assertTrue(inventory.isOnesieAddToCartDisplayed(), "Onesie Add to Cart not displayed after reset");
            Assert.assertTrue(inventory.isRedShirtAddToCartDisplayed(), "Red Shirt Add to Cart not displayed after reset");
            
            test.pass("✅ Reset App State functionality works correctly - cart cleared and all buttons reset to 'Add to cart'");
            DBManager.insertSidebarTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertSidebarTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("sidebar", "ITC_06_Reset");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    // Test Case 7: Verify all sidebar elements are displayed when opened
    @Test(priority = 7)
    public void ITC_07_VerifyAllSidebarElementsDisplay() {
        test = extent.createTest("ITC_07_VerifyAllSidebarElementsDisplay - Verify All Sidebar Elements");
        try {
            // Open sidebar
            sidebar.clickOpenBtn();
            Thread.sleep(2000);
            
            // Verify all elements are displayed
            boolean allItems_visible = sidebar.isAllItemsDisplayed();
            boolean about_visible = sidebar.isAboutDisplayed();
            boolean logout_visible = sidebar.isLogoutDisplayed();
            boolean reset_visible = sidebar.isResetDisplayed();
            boolean close_visible = sidebar.isCloseBtnDisplayed();
            
            Assert.assertTrue(allItems_visible, "All Items link is not displayed");
            Assert.assertTrue(about_visible, "About link is not displayed");
            Assert.assertTrue(logout_visible, "Logout link is not displayed");
            Assert.assertTrue(reset_visible, "Reset App State link is not displayed");
            Assert.assertTrue(close_visible, "Close button is not displayed");
            
            test.pass("✅ All sidebar elements are displayed correctly when sidebar is opened");
            DBManager.insertSidebarTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertSidebarTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("sidebar", "ITC_07_AllElements");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    // Test Case 8: Verify sidebar toggle functionality
    @Test(priority = 8)
    public void ITC_08_VerifySidebarToggleFunctionality() {
        test = extent.createTest("ITC_08_VerifySidebarToggleFunctionality - Verify Sidebar Open/Close Toggle");
        try {
            // Ensure we're logged in and on inventory page
            BrowserFactory.driver.get("https://www.saucedemo.com/");
            login.enterUsername("standard_user");
            login.enterPassword("secret_sauce");
            login.clickLogin();
            Thread.sleep(2000);
            
            // Verify open button is displayed initially
            boolean openBtn_visible = sidebar.isOpenBtnDisplayed();
            Assert.assertTrue(openBtn_visible, "Open button is not displayed initially");
            
            // Open sidebar
            sidebar.clickOpenBtn();
            Thread.sleep(3000);
            
            // Verify close button is now displayed
            boolean closeBtn_visible = sidebar.isCloseBtnDisplayed();
            Assert.assertTrue(closeBtn_visible, "Close button is not displayed after opening sidebar");
            
            // Close sidebar
            sidebar.clickCloseBtn();
            Thread.sleep(2000);
            
            // Verify open button is displayed again
            boolean openBtn_visible_again = sidebar.isOpenBtnDisplayed();
            Assert.assertTrue(openBtn_visible_again, "Open button is not displayed after closing sidebar");
            
            test.pass("✅ Sidebar toggle functionality works correctly");
            DBManager.insertSidebarTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertSidebarTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("sidebar", "ITC_08_Toggle");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    // Test Case 9: Verify sidebar elements are enabled when displayed
    @Test(priority = 9)
    public void ITC_09_VerifyAllSidebarElementsEnabled() {
        test = extent.createTest("ITC_09_VerifyAllSidebarElementsEnabled - Verify All Sidebar Elements Are Enabled");
        try {
            // Open sidebar
            sidebar.clickOpenBtn();
            Thread.sleep(2000);
            
            // Verify all elements are enabled
            boolean allItems_enabled = sidebar.isAllItemsEnabled();
            boolean about_enabled = sidebar.isAboutEnabled();
            boolean logout_enabled = sidebar.isLogoutEnabled();
            boolean reset_enabled = sidebar.isResetEnabled();
            boolean close_enabled = sidebar.isCloseBtnEnabled();
            
            Assert.assertTrue(allItems_enabled, "All Items link is not enabled");
            Assert.assertTrue(about_enabled, "About link is not enabled");
            Assert.assertTrue(logout_enabled, "Logout link is not enabled");
            Assert.assertTrue(reset_enabled, "Reset App State link is not enabled");
            Assert.assertTrue(close_enabled, "Close button is not enabled");
            
            test.pass("✅ All sidebar elements are enabled correctly");
            DBManager.insertSidebarTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertSidebarTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("sidebar", "ITC_09_Enabled");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
 
    
    @AfterSuite
    public void tearDown() {
        DBManager.closeDB();
        BrowserFactory.driver.quit();
        if (extent != null) {
            extent.flush();
        }
    }
}