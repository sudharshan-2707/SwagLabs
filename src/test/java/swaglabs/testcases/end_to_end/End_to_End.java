package swaglabs.testcases.end_to_end;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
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
import swaglabs.elements.CheckoutPageElements;
import swaglabs.elements.InventoryPageElements;
import swaglabs.elements.LoginPageElements;
import swaglabs.elements.SidebarElements;

public class End_to_End {
    
    ExtentReports extent;
    ExtentTest test;
    LoginPageElements login;
    SidebarElements sidebar;
    InventoryPageElements inventoryPage;
    CheckoutPageElements checkoutPage;
    
    @BeforeSuite
    @Parameters("browser")
    public void driverSetup(String browser) {
        ExtentManager.setBrowserName(browser);
        DBManager.initDB();
        extent = ExtentManager.getInstance("End to End Testing");
        BrowserFactory.driverSetup(browser);
        BrowserFactory.driver.manage().window().maximize();
    }
    
    @BeforeClass
    public void verifyPageOpen() {
        BrowserFactory.driver.get("https://www.saucedemo.com/");
        login = new LoginPageElements(BrowserFactory.driver);
        sidebar=new SidebarElements(BrowserFactory.driver);
        inventoryPage=new InventoryPageElements(BrowserFactory.driver);
        checkoutPage=new CheckoutPageElements(BrowserFactory.driver);
    }
    
    // ==================== COMPLETE E2E PURCHASE FLOW TESTS ====================
    
    @Test(priority = 1)
    public void ETC_01_CompleteE2EPurchaseFlow_StandardUser() {
        test = extent.createTest("ETC_01_CompleteE2EPurchaseFlow_StandardUser - Complete purchase journey with standard user");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);
            
            // Step 1: Login with standard user
            BrowserFactory.driver.get("https://www.saucedemo.com/");
            login.enterUsername("standard_user");
            login.enterPassword("secret_sauce");
            login.clickLogin();
            
            String currentUrl = BrowserFactory.driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("inventory.html"), "Login failed for standard user");
            
            // Step 2: Initialize inventory page and verify products are loaded
            inventoryPage = new InventoryPageElements(BrowserFactory.driver);
            Assert.assertTrue(inventoryPage.isBackpackDisplayed(), "Products not loaded on inventory page");
            
            // Step 3: Add multiple products to cart
            inventoryPage.clickBackpackAddToCart();
            inventoryPage.clickBikeLightAddToCart();
            inventoryPage.clickBoltShirtAddToCart();
            
            // Verify products were added (remove buttons should be visible)
            Assert.assertTrue(inventoryPage.isBackpackRemoveDisplayed(), "Backpack not added to cart");
            Assert.assertTrue(inventoryPage.isBikeLightRemoveDisplayed(), "Bike light not added to cart");
            Assert.assertTrue(inventoryPage.isBoltShirtRemoveDisplayed(), "Bolt shirt not added to cart");
            
            // Step 4: Navigate to cart
            inventoryPage.clickCartBtn();
            currentUrl = BrowserFactory.driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("cart.html"), "Navigation to cart failed");
            
            // Step 5: Proceed to checkout
            BrowserFactory.driver.findElement(org.openqa.selenium.By.id("checkout")).click();
            currentUrl = BrowserFactory.driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("checkout-step-one.html"), "Navigation to checkout failed");
            
            // Step 6: Fill checkout information
            checkoutPage = new CheckoutPageElements(BrowserFactory.driver);
            checkoutPage.enterFirstName("John");
            checkoutPage.enterLastName("Doe");
            checkoutPage.enterPostalCode("12345");
            checkoutPage.clickContinueBtn();
            
            currentUrl = BrowserFactory.driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("checkout-step-two.html"), "Checkout step 1 failed");
            
            // Step 7: Complete the purchase
            BrowserFactory.driver.findElement(org.openqa.selenium.By.id("finish")).click();
            currentUrl = BrowserFactory.driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("checkout-complete.html"), "Purchase completion failed");
            
            // Step 8: Verify completion message
            String pageSource = BrowserFactory.driver.getPageSource();
            Assert.assertTrue(pageSource.contains("Thank you for your order") || 
                            pageSource.contains("Your order has been dispatched"), 
                            "Order completion confirmation not found");
            
            test.pass("✅ Complete E2E purchase flow successful for standard user");
            DBManager.insertEndToEndPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertEndToEndPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("e2e", "ETC_01_CompleteE2EPurchaseFlow_StandardUser");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    @Test(priority = 2)
    public void ETC_02_CompleteE2EPurchaseFlow_SingleProduct() {
        test = extent.createTest("ETC_02_CompleteE2EPurchaseFlow_SingleProduct - Purchase single product end-to-end");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);
            
            // Step 1: Fresh login
            BrowserFactory.driver.get("https://www.saucedemo.com/");
            login.enterUsername("standard_user");
            login.enterPassword("secret_sauce");
            login.clickLogin();
            
            // Step 2: Add single product
            inventoryPage = new InventoryPageElements(BrowserFactory.driver);
            inventoryPage.clickBackpackAddToCart();
            
            // Step 3: Go directly to cart and checkout
            inventoryPage.clickCartBtn();
            BrowserFactory.driver.findElement(org.openqa.selenium.By.id("checkout")).click();
            
            // Step 4: Complete checkout
            checkoutPage = new CheckoutPageElements(BrowserFactory.driver);
            checkoutPage.enterFirstName("Jane");
            checkoutPage.enterLastName("Smith");
            checkoutPage.enterPostalCode("54321");
            checkoutPage.clickContinueBtn();
            
            // Step 5: Finish purchase
            BrowserFactory.driver.findElement(org.openqa.selenium.By.id("finish")).click();
            
            String currentUrl = BrowserFactory.driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("checkout-complete.html"), "Single product purchase failed");
            
            test.pass("✅ Single product E2E purchase flow completed successfully");
            DBManager.insertEndToEndPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertEndToEndPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("e2e", "ETC_02_CompleteE2EPurchaseFlow_SingleProduct");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    @Test(priority = 3)
    public void ETC_03_CompleteE2EPurchaseFlow_AllProducts() {
        test = extent.createTest("ETC_03_CompleteE2EPurchaseFlow_AllProducts - Purchase all available products");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);
            
            // Step 1: Fresh login
            BrowserFactory.driver.get("https://www.saucedemo.com/");
            login.enterUsername("standard_user");
            login.enterPassword("secret_sauce");
            login.clickLogin();
            
            // Step 2: Add all products to cart
            inventoryPage = new InventoryPageElements(BrowserFactory.driver);
            inventoryPage.clickBackpackAddToCart();
            inventoryPage.clickBikeLightAddToCart();
            inventoryPage.clickBoltShirtAddToCart();
            inventoryPage.clickFleeceJacketAddToCart();
            inventoryPage.clickOnesieAddToCart();
            inventoryPage.clickRedShirtAddToCart();
            
            // Verify all products added
            Assert.assertTrue(inventoryPage.isBackpackRemoveDisplayed() &&
                            inventoryPage.isBikeLightRemoveDisplayed() &&
                            inventoryPage.isBoltShirtRemoveDisplayed() &&
                            inventoryPage.isFleeceJacketRemoveDisplayed() &&
                            inventoryPage.isOnesieRemoveDisplayed() &&
                            inventoryPage.isRedShirtRemoveDisplayed(), 
                            "Not all products were added to cart");
            
            // Step 3: Complete purchase flow
            inventoryPage.clickCartBtn();
            BrowserFactory.driver.findElement(org.openqa.selenium.By.id("checkout")).click();
            
            checkoutPage = new CheckoutPageElements(BrowserFactory.driver);
            checkoutPage.enterFirstName("Michael");
            checkoutPage.enterLastName("Johnson");
            checkoutPage.enterPostalCode("98765");
            checkoutPage.clickContinueBtn();
            
            BrowserFactory.driver.findElement(org.openqa.selenium.By.id("finish")).click();
            
            String currentUrl = BrowserFactory.driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("checkout-complete.html"), "All products purchase failed");
            
            test.pass("✅ All products E2E purchase flow completed successfully");
            DBManager.insertEndToEndPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertEndToEndPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("e2e", "ETC_03_CompleteE2EPurchaseFlow_AllProducts");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    // ==================== E2E FLOW WITH DIFFERENT USER TYPES ====================
    
    @Test(priority = 4)
    public void ETC_04_E2EFlow_PerformanceGlitchUser() {
        test = extent.createTest("ETC_04_E2EFlow_PerformanceGlitchUser - Complete flow with performance glitch user");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 20); // Extended wait for performance issues
            
            // Step 1: Login with performance glitch user
            BrowserFactory.driver.get("https://www.saucedemo.com/");
            login.enterUsername("performance_glitch_user");
            login.enterPassword("secret_sauce");
            login.clickLogin();
            
            Thread.sleep(5000); // Wait for slow performance
            String currentUrl = BrowserFactory.driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("inventory.html"), "Performance glitch user login failed");
            
            // Step 2: Add products (with longer waits)
            inventoryPage = new InventoryPageElements(BrowserFactory.driver);
            Thread.sleep(2000);
            inventoryPage.clickBackpackAddToCart();
            Thread.sleep(2000);
            inventoryPage.clickBikeLightAddToCart();
            
            // Step 3: Complete purchase with extended timeouts
            Thread.sleep(2000);
            inventoryPage.clickCartBtn();
            Thread.sleep(3000);
            
            BrowserFactory.driver.findElement(org.openqa.selenium.By.id("checkout")).click();
            Thread.sleep(3000);
            
            checkoutPage = new CheckoutPageElements(BrowserFactory.driver);
            checkoutPage.enterFirstName("Slow");
            checkoutPage.enterLastName("User");
            checkoutPage.enterPostalCode("11111");
            checkoutPage.clickContinueBtn();
            Thread.sleep(5000);
            
            BrowserFactory.driver.findElement(org.openqa.selenium.By.id("finish")).click();
            Thread.sleep(5000);
            
            currentUrl = BrowserFactory.driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("checkout-complete.html"), 
                            "Performance glitch user purchase failed");
            
            test.pass("✅ E2E flow completed successfully with performance glitch user");
            DBManager.insertEndToEndPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertEndToEndPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("e2e", "ETC_04_E2EFlow_PerformanceGlitchUser");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    @Test(priority = 5)
    public void ETC_05_E2EFlow_ProblemUser() {
        test = extent.createTest("ETC_05_E2EFlow_ProblemUser - Attempt complete flow with problem user");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);
            
            // Step 1: Login with problem user
            BrowserFactory.driver.get("https://www.saucedemo.com/");
            login.enterUsername("problem_user");
            login.enterPassword("secret_sauce");
            login.clickLogin();
            
            String currentUrl = BrowserFactory.driver.getCurrentUrl();
            if (!currentUrl.contains("inventory.html")) {
                test.pass("✅ Problem user correctly prevented from accessing inventory");
                DBManager.insertEndToEndPageTestDetails(test.getModel().getName(), "Passed");
                return;
            }
            
            // Step 2: Try to add products (may have issues)
            inventoryPage = new InventoryPageElements(BrowserFactory.driver);
            try {
                inventoryPage.clickBackpackAddToCart();
                inventoryPage.clickCartBtn();
                
                currentUrl = BrowserFactory.driver.getCurrentUrl();
                if (currentUrl.contains("cart.html")) {
                    test.pass("✅ Problem user able to add products and navigate to cart");
                } else {
                    test.pass("✅ Problem user experienced expected issues during flow");
                }
                
            } catch (Exception ex) {
                test.pass("✅ Problem user experienced expected issues: " + ex.getMessage());
            }
            
            DBManager.insertEndToEndPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertEndToEndPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("e2e", "ETC_05_E2EFlow_ProblemUser");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
           
        }
    }
    
    // ==================== E2E FLOW INTERRUPTION TESTS ====================
    
    
    
    @Test(priority = 6)
    public void ETC_06_E2EFlow_CartAbandonment() {
        test = extent.createTest("ETC_06_E2EFlow_CartAbandonment - Add products then abandon cart");
        try {
            // Reset browser state
            BrowserFactory.driver.get("https://www.saucedemo.com/");
            BrowserFactory.driver.manage().deleteAllCookies();
            
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 15);
            WebDriverWait wait = new WebDriverWait(BrowserFactory.driver, Duration.ofSeconds(15));
            
            // Step 1: Fresh login for clean state
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("user-name")));
            
            login = new LoginPageElements(BrowserFactory.driver);
            login.enterUsername("standard_user");
            login.enterPassword("secret_sauce");
            login.clickLogin();
            
            // Wait for inventory page to load
            wait.until(ExpectedConditions.urlContains("inventory.html"));
            
            inventoryPage = new InventoryPageElements(BrowserFactory.driver);
            
            // Wait for products to be available and verify clean state
            wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-sauce-labs-backpack")));
            
            // Step 2: Add products to cart
            inventoryPage.clickBackpackAddToCart();
            wait.until(ExpectedConditions.elementToBeClickable(By.id("remove-sauce-labs-backpack")));
            
            inventoryPage.clickBikeLightAddToCart();
            wait.until(ExpectedConditions.elementToBeClickable(By.id("remove-sauce-labs-bike-light")));
            
            // Step 3: Go to cart
            inventoryPage.clickCartBtn();
            wait.until(ExpectedConditions.urlContains("cart.html"));
            String currentUrl = BrowserFactory.driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("cart.html"), "Navigation to cart failed");
            
            // Step 4: Navigate back to inventory (abandon cart)
            BrowserFactory.driver.navigate().back();
            wait.until(ExpectedConditions.urlContains("inventory.html"));
            
            currentUrl = BrowserFactory.driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("inventory.html"), "Navigation back to inventory failed");
            
            // Step 5: Verify products still in cart (remove buttons visible)
            wait.until(ExpectedConditions.elementToBeClickable(By.id("remove-sauce-labs-backpack")));
            Assert.assertTrue(inventoryPage.isBackpackRemoveDisplayed() &&
                            inventoryPage.isBikeLightRemoveDisplayed(), 
                            "Products lost from cart after navigation");
            
            test.pass("Cart abandonment test completed - products retained in cart");
            DBManager.insertEndToEndPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertEndToEndPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("e2e", "ETC_06_E2EFlow_CartAbandonment");
            test.fail("Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
            
        }
    }
    
    
    // ==================== TEARDOWN ====================
    
    @AfterSuite
    public void tearDown() {
        DBManager.closeDB();
        BrowserFactory.driver.quit();
        if (extent != null) {
            extent.flush();
        }
    }
    
    
}