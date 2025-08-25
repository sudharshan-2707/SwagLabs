package swaglabs.testcases.integration;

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

public class InventoryPage {

    private InventoryPageElements inventoryPage;
    private ExtentTest test;
    private ExtentReports extent;
    private LoginPageElements login;
    
    @BeforeSuite
    @Parameters("browser")
    public void driverSetup(String browser) {
        ExtentManager.setBrowserName(browser);
        DBManager.initDB();
        extent = ExtentManager.getInstance("InventoryPage");
        BrowserFactory.driverSetup(browser);
        BrowserFactory.driver.manage().window().maximize();
    }
    
    @BeforeClass
    public void verifyPageOpen() {
        BrowserFactory.driver.get("https://www.saucedemo.com/");
        login = new LoginPageElements(BrowserFactory.driver); 
        inventoryPage = new InventoryPageElements(BrowserFactory.driver); 
        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();
        
        // Apply implicit wait
        ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);
    }
    
    // ========== HEADER TESTS ==========

    @Test(priority = 1)
    public void ITC_01_VerifySwagLabsLogoDisplay() {
        test = extent.createTest("ITC_01_VerifySwagLabsLogoDisplay - Verify Swag Labs Logo Display");
        try {
            boolean logoDisplayed = inventoryPage.isSwagLabsLogoDisplayed();
            
            Assert.assertTrue(logoDisplayed, "Swag Labs logo is not displayed on inventory page");
            
            test.pass("✅ Swag Labs logo is displayed successfully");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_01_SwagLabsLogo");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 2)
    public void ITC_02_VerifyMenuButtonDisplayAndFunctionality() {
        test = extent.createTest("ITC_02_VerifyMenuButtonDisplayAndFunctionality - Verify Menu Button");
        try {
            boolean menuBtnVisible = inventoryPage.isMenuBtnDisplayed();
            boolean menuBtnEnabled = inventoryPage.isMenuBtnEnabled();
            
            Assert.assertTrue(menuBtnVisible && menuBtnEnabled, "Menu button is not visible or enabled");
            
            // Click menu button
            inventoryPage.clickMenuBtn();
            Thread.sleep(2000); // Wait for menu to open
            
            test.pass("✅ Menu button is displayed and functional");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_02_MenuButton");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 3)
    public void ITC_03_VerifyCartButtonDisplayAndFunctionality() {
        test = extent.createTest("ITC_03_VerifyCartButtonDisplayAndFunctionality - Verify Cart Button");
        try {
            boolean cartBtnVisible = inventoryPage.isCartBtnDisplayed();
            boolean cartBtnEnabled = inventoryPage.isCartBtnEnabled();
            
            Assert.assertTrue(cartBtnVisible && cartBtnEnabled, "Cart button is not visible or enabled");
            
            // Click cart button
            inventoryPage.clickCartBtn();
            Thread.sleep(2000); // Wait for navigation
            
            test.pass("✅ Cart button is displayed and functional");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            BrowserFactory.driver.navigate().back();
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 3);
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_03_CartButton");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    // ========== SORT FUNCTIONALITY TESTS ==========

    @Test(priority = 4)
    public void ITC_04_VerifySortDropdownDisplayAndFunctionality() {
        test = extent.createTest("ITC_04_VerifySortDropdownDisplayAndFunctionality - Verify Sort Dropdown");
        try {
            boolean sortDropdownVisible = inventoryPage.isSortDropdownDisplayed();
            boolean sortDropdownEnabled = inventoryPage.isSortDropdownEnabled();
            
            Assert.assertTrue(sortDropdownVisible && sortDropdownEnabled, "Sort dropdown is not visible or enabled");
            
            // Click sort dropdown
            inventoryPage.clickSortDropdown();
            Thread.sleep(1000); // Wait for dropdown to open
            
            test.pass("✅ Sort dropdown is displayed and functional");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_04_SortDropdown");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    // ========== BACKPACK PRODUCT TESTS ==========

    @Test(priority = 5)
    public void ITC_05_VerifyBackpackProductDisplay() {
        test = extent.createTest("ITC_05_VerifyBackpackProductDisplay - Verify Backpack Product Elements");
        try {
            boolean backpackDisplayed = inventoryPage.isBackpackDisplayed();
            boolean nameDisplayed = inventoryPage.isBackpackNameDisplayed();
            boolean descDisplayed = inventoryPage.isBackpackDescriptionDisplayed();
            boolean costDisplayed = inventoryPage.isBackpackCostDisplayed();
            boolean imageDisplayed = inventoryPage.isBackpackImageDisplayed();
            
            Assert.assertTrue(backpackDisplayed && nameDisplayed && descDisplayed && 
                            costDisplayed && imageDisplayed, 
                            "One or more backpack elements are not displayed");
            
            test.pass("✅ All backpack product elements are displayed");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_05_BackpackDisplay");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 6)
    public void ITC_06_VerifyBackpackProductDetails() {
        test = extent.createTest("ITC_06_VerifyBackpackProductDetails - Verify Backpack Product Text Content");
        try {
            String backpackName = inventoryPage.getBackpackName();
            String backpackDesc = inventoryPage.getBackpackDescription();
            String backpackCost = inventoryPage.getBackpackCost();
            
            Assert.assertNotNull(backpackName, "Backpack name is null");
            Assert.assertNotNull(backpackDesc, "Backpack description is null");
            Assert.assertNotNull(backpackCost, "Backpack cost is null");
            Assert.assertFalse(backpackName.isEmpty(), "Backpack name is empty");
            Assert.assertFalse(backpackDesc.isEmpty(), "Backpack description is empty");
            Assert.assertFalse(backpackCost.isEmpty(), "Backpack cost is empty");
            
            test.pass("✅ Backpack product details are valid - Name: " + backpackName + 
                     ", Cost: " + backpackCost);
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_06_BackpackDetails");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 7)
    public void ITC_07_VerifyBackpackAddToCartFunctionality() {
        test = extent.createTest("ITC_07_VerifyBackpackAddToCartFunctionality - Verify Backpack Add to Cart");
        try {
            boolean addToCartDisplayed = inventoryPage.isBackpackAddToCartDisplayed();
            boolean addToCartEnabled = inventoryPage.isBackpackAddToCartEnabled();
            
            Assert.assertTrue(addToCartDisplayed && addToCartEnabled, 
                            "Backpack add to cart button is not visible or enabled");
            
            // Click add to cart
            inventoryPage.clickBackpackAddToCart();
            Thread.sleep(1000); // Wait for state change
            
            // Verify remove button appears
            boolean removeDisplayed = inventoryPage.isBackpackRemoveDisplayed();
            Assert.assertTrue(removeDisplayed, "Remove button did not appear after adding to cart");
            
            test.pass("✅ Backpack add to cart functionality is working");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_07_BackpackAddToCart");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 8, dependsOnMethods = "ITC_07_VerifyBackpackAddToCartFunctionality")
    public void ITC_08_VerifyBackpackRemoveFunctionality() {
        test = extent.createTest("ITC_08_VerifyBackpackRemoveFunctionality - Verify Backpack Remove from Cart");
        try {
            boolean removeDisplayed = inventoryPage.isBackpackRemoveDisplayed();
            boolean removeEnabled = inventoryPage.isBackpackRemoveEnabled();
            
            Assert.assertTrue(removeDisplayed && removeEnabled, 
                            "Backpack remove button is not visible or enabled");
            
            // Click remove
            inventoryPage.clickBackpackRemove();
            Thread.sleep(1000); // Wait for state change
            
            // Verify add to cart button reappears
            boolean addToCartDisplayed = inventoryPage.isBackpackAddToCartDisplayed();
            Assert.assertTrue(addToCartDisplayed, "Add to cart button did not reappear after removing");
            
            test.pass("✅ Backpack remove functionality is working");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_08_BackpackRemove");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    // ========== BIKE LIGHT PRODUCT TESTS ==========

    @Test(priority = 9)
    public void ITC_09_VerifyBikeLightProductDisplay() {
        test = extent.createTest("ITC_09_VerifyBikeLightProductDisplay - Verify Bike Light Product Elements");
        try {
            boolean bikeLightDisplayed = inventoryPage.isBikeLightDisplayed();
            boolean nameDisplayed = inventoryPage.isBikeLightNameDisplayed();
            boolean descDisplayed = inventoryPage.isBikeLightDescriptionDisplayed();
            boolean costDisplayed = inventoryPage.isBikeLightCostDisplayed();
            boolean imageDisplayed = inventoryPage.isBikeLightImageDisplayed();
            
            Assert.assertTrue(bikeLightDisplayed && nameDisplayed && descDisplayed && 
                            costDisplayed && imageDisplayed, 
                            "One or more bike light elements are not displayed");
            
            test.pass("✅ All bike light product elements are displayed");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_09_BikeLightDisplay");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 10)
    public void ITC_10_VerifyBikeLightAddToCartFunctionality() {
        test = extent.createTest("ITC_10_VerifyBikeLightAddToCartFunctionality - Verify Bike Light Add to Cart");
        try {
            boolean addToCartDisplayed = inventoryPage.isBikeLightAddToCartDisplayed();
            boolean addToCartEnabled = inventoryPage.isBikeLightAddToCartEnabled();
            
            Assert.assertTrue(addToCartDisplayed && addToCartEnabled, 
                            "Bike light add to cart button is not visible or enabled");
            
            inventoryPage.clickBikeLightAddToCart();
            Thread.sleep(1000);
            
            boolean removeDisplayed = inventoryPage.isBikeLightRemoveDisplayed();
            Assert.assertTrue(removeDisplayed, "Remove button did not appear after adding to cart");
            
            test.pass("✅ Bike light add to cart functionality is working");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_10_BikeLightAddToCart");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    // ========== BOLT T-SHIRT PRODUCT TESTS ==========

    @Test(priority = 11)
    public void ITC_11_VerifyBoltShirtProductDisplay() {
        test = extent.createTest("ITC_11_VerifyBoltShirtProductDisplay - Verify Bolt T-Shirt Product Elements");
        try {
            boolean boltShirtDisplayed = inventoryPage.isBoltShirtDisplayed();
            boolean nameDisplayed = inventoryPage.isBoltShirtNameDisplayed();
            boolean descDisplayed = inventoryPage.isBoltShirtDescriptionDisplayed();
            boolean costDisplayed = inventoryPage.isBoltShirtCostDisplayed();
            boolean imageDisplayed = inventoryPage.isBoltShirtImageDisplayed();
            
            Assert.assertTrue(boltShirtDisplayed && nameDisplayed && descDisplayed && 
                            costDisplayed && imageDisplayed, 
                            "One or more bolt shirt elements are not displayed");
            
            test.pass("✅ All bolt shirt product elements are displayed");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_11_BoltShirtDisplay");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 12)
    public void ITC_12_VerifyBoltShirtAddToCartFunctionality() {
        test = extent.createTest("ITC_12_VerifyBoltShirtAddToCartFunctionality - Verify Bolt Shirt Add to Cart");
        try {
            boolean addToCartDisplayed = inventoryPage.isBoltShirtAddToCartDisplayed();
            boolean addToCartEnabled = inventoryPage.isBoltShirtAddToCartEnabled();
            
            Assert.assertTrue(addToCartDisplayed && addToCartEnabled, 
                            "Bolt shirt add to cart button is not visible or enabled");
            
            inventoryPage.clickBoltShirtAddToCart();
            Thread.sleep(1000);
            
            boolean removeDisplayed = inventoryPage.isBoltShirtRemoveDisplayed();
            Assert.assertTrue(removeDisplayed, "Remove button did not appear after adding to cart");
            
            test.pass("✅ Bolt shirt add to cart functionality is working");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_12_BoltShirtAddToCart");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    // ========== FLEECE JACKET PRODUCT TESTS ==========

    @Test(priority = 13)
    public void ITC_13_VerifyFleeceJacketProductDisplay() {
        test = extent.createTest("ITC_13_VerifyFleeceJacketProductDisplay - Verify Fleece Jacket Product Elements");
        try {
            boolean fleeceJacketDisplayed = inventoryPage.isFleeceJacketDisplayed();
            boolean nameDisplayed = inventoryPage.isFleeceJacketNameDisplayed();
            boolean descDisplayed = inventoryPage.isFleeceJacketDescriptionDisplayed();
            boolean costDisplayed = inventoryPage.isFleeceJacketCostDisplayed();
            boolean imageDisplayed = inventoryPage.isFleeceJacketImageDisplayed();
            
            Assert.assertTrue(fleeceJacketDisplayed && nameDisplayed && descDisplayed && 
                            costDisplayed && imageDisplayed, 
                            "One or more fleece jacket elements are not displayed");
            
            test.pass("✅ All fleece jacket product elements are displayed");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_13_FleeceJacketDisplay");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 14)
    public void ITC_14_VerifyFleeceJacketAddToCartFunctionality() {
        test = extent.createTest("ITC_14_VerifyFleeceJacketAddToCartFunctionality - Verify Fleece Jacket Add to Cart");
        try {
            boolean addToCartDisplayed = inventoryPage.isFleeceJacketAddToCartDisplayed();
            boolean addToCartEnabled = inventoryPage.isFleeceJacketAddToCartEnabled();
            
            Assert.assertTrue(addToCartDisplayed && addToCartEnabled, 
                            "Fleece jacket add to cart button is not visible or enabled");
            
            inventoryPage.clickFleeceJacketAddToCart();
            Thread.sleep(1000);
            
            boolean removeDisplayed = inventoryPage.isFleeceJacketRemoveDisplayed();
            Assert.assertTrue(removeDisplayed, "Remove button did not appear after adding to cart");
            
            test.pass("✅ Fleece jacket add to cart functionality is working");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_14_FleeceJacketAddToCart");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    // ========== ONESIE PRODUCT TESTS ==========

    @Test(priority = 15)
    public void ITC_15_VerifyOnesieProductDisplay() {
        test = extent.createTest("ITC_15_VerifyOnesieProductDisplay - Verify Onesie Product Elements");
        try {
            boolean onesieDisplayed = inventoryPage.isOnesieDisplayed();
            boolean nameDisplayed = inventoryPage.isOnesieNameDisplayed();
            boolean descDisplayed = inventoryPage.isOnesieDescriptionDisplayed();
            boolean costDisplayed = inventoryPage.isOnesieCostDisplayed();
            boolean imageDisplayed = inventoryPage.isOnesieImageDisplayed();
            
            Assert.assertTrue(onesieDisplayed && nameDisplayed && descDisplayed && 
                            costDisplayed && imageDisplayed, 
                            "One or more onesie elements are not displayed");
            
            test.pass("✅ All onesie product elements are displayed");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_15_OnesieDisplay");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 16)
    public void ITC_16_VerifyOnesieAddToCartFunctionality() {
        test = extent.createTest("ITC_16_VerifyOnesieAddToCartFunctionality - Verify Onesie Add to Cart");
        try {
            boolean addToCartDisplayed = inventoryPage.isOnesieAddToCartDisplayed();
            boolean addToCartEnabled = inventoryPage.isOnesieAddToCartEnabled();
            
            Assert.assertTrue(addToCartDisplayed && addToCartEnabled, 
                            "Onesie add to cart button is not visible or enabled");
            
            inventoryPage.clickOnesieAddToCart();
            Thread.sleep(1000);
            
            boolean removeDisplayed = inventoryPage.isOnesieRemoveDisplayed();
            Assert.assertTrue(removeDisplayed, "Remove button did not appear after adding to cart");
            
            test.pass("✅ Onesie add to cart functionality is working");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_16_OnesieAddToCart");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    // ========== RED T-SHIRT PRODUCT TESTS ==========

    @Test(priority = 17)
    public void ITC_17_VerifyRedShirtProductDisplay() {
        test = extent.createTest("ITC_17_VerifyRedShirtProductDisplay - Verify Red T-Shirt Product Elements");
        try {
            boolean redShirtDisplayed = inventoryPage.isRedShirtDisplayed();
            boolean nameDisplayed = inventoryPage.isRedShirtNameDisplayed();
            boolean descDisplayed = inventoryPage.isRedShirtDescriptionDisplayed();
            boolean costDisplayed = inventoryPage.isRedShirtCostDisplayed();
            boolean imageDisplayed = inventoryPage.isRedShirtImageDisplayed();
            
            Assert.assertTrue(redShirtDisplayed && nameDisplayed && descDisplayed && 
                            costDisplayed && imageDisplayed, 
                            "One or more red shirt elements are not displayed");
            
            test.pass("✅ All red shirt product elements are displayed");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_17_RedShirtDisplay");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 18)
    public void ITC_18_VerifyRedShirtAddToCartFunctionality() {
        test = extent.createTest("ITC_18_VerifyRedShirtAddToCartFunctionality - Verify Red Shirt Add to Cart");
        try {
            boolean addToCartDisplayed = inventoryPage.isRedShirtAddToCartDisplayed();
            boolean addToCartEnabled = inventoryPage.isRedShirtAddToCartEnabled();
            
            Assert.assertTrue(addToCartDisplayed && addToCartEnabled, 
                            "Red shirt add to cart button is not visible or enabled");
            
            inventoryPage.clickRedShirtAddToCart();
            Thread.sleep(1000);
            
            boolean removeDisplayed = inventoryPage.isRedShirtRemoveDisplayed();
            Assert.assertTrue(removeDisplayed, "Remove button did not appear after adding to cart");
            
            test.pass("✅ Red shirt add to cart functionality is working");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_18_RedShirtAddToCart");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    // ========== FOOTER TESTS ==========

    @Test(priority = 19)
    public void ITC_19_VerifyFooterElementsDisplay() {
        test = extent.createTest("ITC_19_VerifyFooterElementsDisplay - Verify Footer Elements");
        try {
            boolean twitterDisplayed = inventoryPage.isTwitterDisplayed();
            boolean facebookDisplayed = inventoryPage.isFacebookDisplayed();
            boolean linkedinDisplayed = inventoryPage.isLinkedInDisplayed();
            boolean footerTextDisplayed = inventoryPage.isFooterTextDisplayed();
            
            Assert.assertTrue(twitterDisplayed && facebookDisplayed && linkedinDisplayed && 
                            footerTextDisplayed, 
                            "One or more footer elements are not displayed");
            
            test.pass("✅ All footer elements are displayed");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_19_FooterDisplay");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 20)
    public void ITC_20_VerifyTwitterLinkFunctionality() {
        test = extent.createTest("ITC_20_VerifyTwitterLinkFunctionality - Verify Twitter Link");
        try {
            boolean twitterDisplayed = inventoryPage.isTwitterDisplayed();
            Assert.assertTrue(twitterDisplayed, "Twitter link is not displayed");
            
            inventoryPage.clickTwitter();
            Thread.sleep(2000); // Wait for navigation
            
            test.pass("✅ Twitter link is functional");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_20_TwitterLink");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 21)
    public void ITC_21_VerifyFacebookLinkFunctionality() {
        test = extent.createTest("ITC_21_VerifyFacebookLinkFunctionality - Verify Facebook Link");
        try {
            boolean facebookDisplayed = inventoryPage.isFacebookDisplayed();
            Assert.assertTrue(facebookDisplayed, "Facebook link is not displayed");
            
            inventoryPage.clickFacebook();
            Thread.sleep(2000); // Wait for navigation
            
            test.pass("✅ Facebook link is functional");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_21_FacebookLink");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 22)
    public void ITC_22_VerifyLinkedInLinkFunctionality() {
        test = extent.createTest("ITC_22_VerifyLinkedInLinkFunctionality - Verify LinkedIn Link");
        try {
            boolean linkedinDisplayed = inventoryPage.isLinkedInDisplayed();
            Assert.assertTrue(linkedinDisplayed, "LinkedIn link is not displayed");
            
            inventoryPage.clickLinkedIn();
            Thread.sleep(2000); // Wait for navigation
            
            test.pass("✅ LinkedIn link is functional");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_22_LinkedInLink");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    // ========== INTEGRATION WORKFLOW TESTS ==========

    @Test(priority = 23)
    public void ITC_23_VerifyAddMultipleItemsToCart() {
        test = extent.createTest("ITC_23_VerifyAddMultipleItemsToCart - Add Multiple Items Integration Test");
        try {
            // Ensure we're on inventory page and cart is clean
            ensureInventoryPageIsLoaded();
            clearAllItemsFromCart();
            Thread.sleep(2000); // Extended wait for state stabilization
            
            // Double-check page is ready
            for (int i = 0; i < 3; i++) {
                if (inventoryPage.isSwagLabsLogoDisplayed()) break;
                Thread.sleep(1000);
            }
            
            // Verify initial state with retry mechanism
            boolean backpackReady = false, bikeLightReady = false, boltShirtReady = false;
            
            for (int attempt = 0; attempt < 3; attempt++) {
                try {
                    backpackReady = inventoryPage.isBackpackAddToCartDisplayed();
                    bikeLightReady = inventoryPage.isBikeLightAddToCartDisplayed(); 
                    boltShirtReady = inventoryPage.isBoltShirtAddToCartDisplayed();
                    
                    if (backpackReady && bikeLightReady && boltShirtReady) break;
                    Thread.sleep(1000);
                } catch (Exception e) {
                    Thread.sleep(1000);
                }
            }
            
            Assert.assertTrue(backpackReady, "Backpack add to cart not displayed initially after retries");
            Assert.assertTrue(bikeLightReady, "Bike light add to cart not displayed initially after retries");
            Assert.assertTrue(boltShirtReady, "Bolt shirt add to cart not displayed initially after retries");
            
            // Add items one by one with verification
            inventoryPage.clickBackpackAddToCart();
            Thread.sleep(800);
            for (int i = 0; i < 5; i++) {
                if (inventoryPage.isBackpackRemoveDisplayed()) break;
                Thread.sleep(500);
            }
            Assert.assertTrue(inventoryPage.isBackpackRemoveDisplayed(), "Backpack remove button not displayed after add");
            
            inventoryPage.clickBikeLightAddToCart();
            Thread.sleep(800);
            for (int i = 0; i < 5; i++) {
                if (inventoryPage.isBikeLightRemoveDisplayed()) break;
                Thread.sleep(500);
            }
            Assert.assertTrue(inventoryPage.isBikeLightRemoveDisplayed(), "Bike light remove button not displayed after add");
            
            inventoryPage.clickBoltShirtAddToCart();
            Thread.sleep(800);
            for (int i = 0; i < 5; i++) {
                if (inventoryPage.isBoltShirtRemoveDisplayed()) break;
                Thread.sleep(500);
            }
            Assert.assertTrue(inventoryPage.isBoltShirtRemoveDisplayed(), "Bolt shirt remove button not displayed after add");
            
            // Final verification with retry
            boolean allItemsAdded = false;
            for (int i = 0; i < 3; i++) {
                allItemsAdded = inventoryPage.isBackpackRemoveDisplayed() && 
                               inventoryPage.isBikeLightRemoveDisplayed() && 
                               inventoryPage.isBoltShirtRemoveDisplayed();
                if (allItemsAdded) break;
                Thread.sleep(1000);
            }
            
            Assert.assertTrue(allItemsAdded, "Not all items were successfully added to cart");
            
            test.pass("✅ Multiple items successfully added to cart");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_23_MultipleItemsCart");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 24, dependsOnMethods = "ITC_23_VerifyAddMultipleItemsToCart")
    public void ITC_24_VerifyRemoveMultipleItemsFromCart() {
        test = extent.createTest("ITC_24_VerifyRemoveMultipleItemsFromCart - Remove Multiple Items Integration Test");
        try {
            // Ensure we're on inventory page
            ensureInventoryPageIsLoaded();
            
            // Verify precondition - items should be in cart from previous test
            if (!inventoryPage.isBackpackRemoveDisplayed() || 
                !inventoryPage.isBikeLightRemoveDisplayed() || 
                !inventoryPage.isBoltShirtRemoveDisplayed()) {
                
                // If items not in cart, add them first
                if (inventoryPage.isBackpackAddToCartDisplayed()) inventoryPage.clickBackpackAddToCart();
                Thread.sleep(300);
                if (inventoryPage.isBikeLightAddToCartDisplayed()) inventoryPage.clickBikeLightAddToCart();
                Thread.sleep(300);
                if (inventoryPage.isBoltShirtAddToCartDisplayed()) inventoryPage.clickBoltShirtAddToCart();
                Thread.sleep(500);
            }
            
            // Now remove items
            inventoryPage.clickBackpackRemove();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isBackpackAddToCartDisplayed(), "Backpack add button not displayed after remove");
            
            inventoryPage.clickBikeLightRemove();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isBikeLightAddToCartDisplayed(), "Bike light add button not displayed after remove");
            
            inventoryPage.clickBoltShirtRemove();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isBoltShirtAddToCartDisplayed(), "Bolt shirt add button not displayed after remove");
            
            // Final verification
            boolean allItemsRemoved = inventoryPage.isBackpackAddToCartDisplayed() && 
                                     inventoryPage.isBikeLightAddToCartDisplayed() && 
                                     inventoryPage.isBoltShirtAddToCartDisplayed();
            
            Assert.assertTrue(allItemsRemoved, "Not all items were successfully removed from cart");
            
            test.pass("✅ Multiple items successfully removed from cart");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_24_RemoveMultipleItems");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 25)
    public void ITC_25_VerifyAllProductDetailsAreNotEmpty() {
        test = extent.createTest("ITC_25_VerifyAllProductDetailsAreNotEmpty - Verify All Product Text Content");
        try {
            // Check all product names are not empty
            String[] productNames = {
                inventoryPage.getBackpackName(),
                inventoryPage.getBikeLightName(),
                inventoryPage.getBoltShirtName(),
                inventoryPage.getFleeceJacketName(),
                inventoryPage.getOnesieName(),
                inventoryPage.getRedShirtName()
            };
            
            // Check all product descriptions are not empty
            String[] productDescriptions = {
                inventoryPage.getBackpackDescription(),
                inventoryPage.getBikeLightDescription(),
                inventoryPage.getBoltShirtDescription(),
                inventoryPage.getFleeceJacketDescription(),
                inventoryPage.getOnesieDescription(),
                inventoryPage.getRedShirtDescription()
            };
            
            // Check all product costs are not empty
            String[] productCosts = {
                inventoryPage.getBackpackCost(),
                inventoryPage.getBikeLightCost(),
                inventoryPage.getBoltShirtCost(),
                inventoryPage.getFleeceJacketCost(),
                inventoryPage.getOnesieCost(),
                inventoryPage.getRedShirtCost()
            };
            
            // Validate all names are not null or empty
            for (int i = 0; i < productNames.length; i++) {
                Assert.assertNotNull(productNames[i], "Product name at index " + i + " is null");
                Assert.assertFalse(productNames[i].isEmpty(), "Product name at index " + i + " is empty");
            }
            
            // Validate all descriptions are not null or empty
            for (int i = 0; i < productDescriptions.length; i++) {
                Assert.assertNotNull(productDescriptions[i], "Product description at index " + i + " is null");
                Assert.assertFalse(productDescriptions[i].isEmpty(), "Product description at index " + i + " is empty");
            }
            
            // Validate all costs are not null or empty
            for (int i = 0; i < productCosts.length; i++) {
                Assert.assertNotNull(productCosts[i], "Product cost at index " + i + " is null");
                Assert.assertFalse(productCosts[i].isEmpty(), "Product cost at index " + i + " is empty");
            }
            
            test.pass("✅ All product details are valid and not empty");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_25_AllProductDetails");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 26)
    public void ITC_26_VerifyAllProductImagesDisplay() {
        test = extent.createTest("ITC_26_VerifyAllProductImagesDisplay - Verify All Product Images");
        try {
            boolean backpackImage = inventoryPage.isBackpackImageDisplayed();
            boolean bikeLightImage = inventoryPage.isBikeLightImageDisplayed();
            boolean boltShirtImage = inventoryPage.isBoltShirtImageDisplayed();
            boolean fleeceJacketImage = inventoryPage.isFleeceJacketImageDisplayed();
            boolean onesieImage = inventoryPage.isOnesieImageDisplayed();
            boolean redShirtImage = inventoryPage.isRedShirtImageDisplayed();
            
            Assert.assertTrue(backpackImage, "Backpack image is not displayed");
            Assert.assertTrue(bikeLightImage, "Bike light image is not displayed");
            Assert.assertTrue(boltShirtImage, "Bolt shirt image is not displayed");
            Assert.assertTrue(fleeceJacketImage, "Fleece jacket image is not displayed");
            Assert.assertTrue(onesieImage, "Onesie image is not displayed");
            Assert.assertTrue(redShirtImage, "Red shirt image is not displayed");
            
            test.pass("✅ All product images are displayed");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_26_AllProductImages");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 27)
    public void ITC_27_VerifyAllAddToCartButtonsInitialState() {
        test = extent.createTest("ITC_27_VerifyAllAddToCartButtonsInitialState - Verify Initial Add to Cart State");
        try {
            // Ensure clean state with extended wait
            ensureInventoryPageIsLoaded();
            clearAllItemsFromCart();
            Thread.sleep(3000); // Extended wait for state stabilization
            
            // Verify page is fully loaded
            Assert.assertTrue(inventoryPage.isSwagLabsLogoDisplayed(), "Page not fully loaded");
            
            // Check all add to cart buttons with retry mechanism
            boolean[] buttonStates = new boolean[6];
            
            for (int attempt = 0; attempt < 5; attempt++) {
                try {
                    buttonStates[0] = inventoryPage.isBackpackAddToCartDisplayed() && inventoryPage.isBackpackAddToCartEnabled();
                    buttonStates[1] = inventoryPage.isBikeLightAddToCartDisplayed() && inventoryPage.isBikeLightAddToCartEnabled();
                    buttonStates[2] = inventoryPage.isBoltShirtAddToCartDisplayed() && inventoryPage.isBoltShirtAddToCartEnabled();
                    buttonStates[3] = inventoryPage.isFleeceJacketAddToCartDisplayed() && inventoryPage.isFleeceJacketAddToCartEnabled();
                    buttonStates[4] = inventoryPage.isOnesieAddToCartDisplayed() && inventoryPage.isOnesieAddToCartEnabled();
                    buttonStates[5] = inventoryPage.isRedShirtAddToCartDisplayed() && inventoryPage.isRedShirtAddToCartEnabled();
                    
                    boolean allReady = true;
                    for (boolean state : buttonStates) {
                        if (!state) {
                            allReady = false;
                            break;
                        }
                    }
                    
                    if (allReady) break;
                    
                    if (attempt < 4) {
                        Thread.sleep(1500);
                        // Try clearing cart again if buttons not ready
                        clearAllItemsFromCart();
                        Thread.sleep(1000);
                    }
                    
                } catch (Exception e) {
                    if (attempt == 4) throw e;
                    Thread.sleep(1500);
                }
            }
            
            Assert.assertTrue(buttonStates[0], "Backpack add to cart button is not displayed or enabled");
            Assert.assertTrue(buttonStates[1], "Bike light add to cart button is not displayed or enabled");
            Assert.assertTrue(buttonStates[2], "Bolt shirt add to cart button is not displayed or enabled");
            Assert.assertTrue(buttonStates[3], "Fleece jacket add to cart button is not displayed or enabled");
            Assert.assertTrue(buttonStates[4], "Onesie add to cart button is not displayed or enabled");
            Assert.assertTrue(buttonStates[5], "Red shirt add to cart button is not displayed or enabled");
            
            test.pass("✅ All add to cart buttons are in correct initial state");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_27_AllAddToCartInitial");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    @Test(priority = 28)
    public void ITC_28_VerifyAddAndRemoveToggleFunctionality() {
        test = extent.createTest("ITC_28_VerifyAddAndRemoveToggleFunctionality - Verify Add/Remove Toggle for All Products");
        try {
            // Ensure clean state
            ensureInventoryPageIsLoaded();
            clearAllItemsFromCart();
            Thread.sleep(1000);
            
            // Test toggle for each product individually
            // Backpack
            inventoryPage.clickBackpackAddToCart();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isBackpackRemoveDisplayed(), "Backpack remove button not displayed after add");
            inventoryPage.clickBackpackRemove();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isBackpackAddToCartDisplayed(), "Backpack add button not displayed after remove");
            
            // Bike Light
            inventoryPage.clickBikeLightAddToCart();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isBikeLightRemoveDisplayed(), "Bike light remove button not displayed after add");
            inventoryPage.clickBikeLightRemove();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isBikeLightAddToCartDisplayed(), "Bike light add button not displayed after remove");
            
            // Bolt Shirt
            inventoryPage.clickBoltShirtAddToCart();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isBoltShirtRemoveDisplayed(), "Bolt shirt remove button not displayed after add");
            inventoryPage.clickBoltShirtRemove();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isBoltShirtAddToCartDisplayed(), "Bolt shirt add button not displayed after remove");
            
            // Fleece Jacket
            inventoryPage.clickFleeceJacketAddToCart();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isFleeceJacketRemoveDisplayed(), "Fleece jacket remove button not displayed after add");
            inventoryPage.clickFleeceJacketRemove();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isFleeceJacketAddToCartDisplayed(), "Fleece jacket add button not displayed after remove");
            
            // Onesie
            inventoryPage.clickOnesieAddToCart();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isOnesieRemoveDisplayed(), "Onesie remove button not displayed after add");
            inventoryPage.clickOnesieRemove();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isOnesieAddToCartDisplayed(), "Onesie add button not displayed after remove");
            
            // Red Shirt
            inventoryPage.clickRedShirtAddToCart();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isRedShirtRemoveDisplayed(), "Red shirt remove button not displayed after add");
            inventoryPage.clickRedShirtRemove();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isRedShirtAddToCartDisplayed(), "Red shirt add button not displayed after remove");
            
            test.pass("✅ Add/Remove toggle functionality working for all products");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_28_AddRemoveToggle");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    @Test(priority = 29)
    public void ITC_29_VerifyPageLayoutIntegrity() {
        test = extent.createTest("ITC_29_VerifyPageLayoutIntegrity - Verify Complete Page Layout");
        try {
            // Verify header elements
            boolean headerIntegrity = inventoryPage.isSwagLabsLogoDisplayed() && 
                                    inventoryPage.isMenuBtnDisplayed() && 
                                    inventoryPage.isCartBtnDisplayed();
            
            // Verify sort functionality
            boolean sortIntegrity = inventoryPage.isSortDropdownDisplayed();
            
            // Verify all products are displayed
            boolean productsIntegrity = inventoryPage.isBackpackDisplayed() && 
                                      inventoryPage.isBikeLightDisplayed() && 
                                      inventoryPage.isBoltShirtDisplayed() && 
                                      inventoryPage.isFleeceJacketDisplayed() && 
                                      inventoryPage.isOnesieDisplayed() && 
                                      inventoryPage.isRedShirtDisplayed();
            
            // Verify footer elements
            boolean footerIntegrity = inventoryPage.isTwitterDisplayed() && 
                                    inventoryPage.isFacebookDisplayed() && 
                                    inventoryPage.isLinkedInDisplayed() && 
                                    inventoryPage.isFooterTextDisplayed();
            
            Assert.assertTrue(headerIntegrity, "Header elements integrity failed");
            Assert.assertTrue(sortIntegrity, "Sort functionality integrity failed");
            Assert.assertTrue(productsIntegrity, "Products display integrity failed");
            Assert.assertTrue(footerIntegrity, "Footer elements integrity failed");
            
            test.pass("✅ Complete page layout integrity verified");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_29_PageLayoutIntegrity");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 30)
    public void ITC_30_VerifyCompleteUserJourney() {
        test = extent.createTest("ITC_30_VerifyCompleteUserJourney - End-to-End User Journey Test");
        try {
            // Step 1: Ensure clean start
            ensureInventoryPageIsLoaded();
            clearAllItemsFromCart();
            Thread.sleep(1000);
            
            // Step 2: Verify page load
            Assert.assertTrue(inventoryPage.isSwagLabsLogoDisplayed(), "Page did not load properly");
            
            // Step 3: Interact with sort dropdown
            inventoryPage.clickSortDropdown();
            Thread.sleep(1000);
            
            // Step 4: Add items to cart (simulate shopping)
            inventoryPage.clickBackpackAddToCart();
            Thread.sleep(500);
            inventoryPage.clickFleeceJacketAddToCart();
            Thread.sleep(500);
            inventoryPage.clickOnesieAddToCart();
            Thread.sleep(500);
            
            // Step 5: Verify items were added
            Assert.assertTrue(inventoryPage.isBackpackRemoveDisplayed(), "Backpack not added to cart");
            Assert.assertTrue(inventoryPage.isFleeceJacketRemoveDisplayed(), "Fleece jacket not added to cart");
            Assert.assertTrue(inventoryPage.isOnesieRemoveDisplayed(), "Onesie not added to cart");
            
            // Step 6: Remove one item (change mind)
            inventoryPage.clickBackpackRemove();
            Thread.sleep(500);
            Assert.assertTrue(inventoryPage.isBackpackAddToCartDisplayed(), "Backpack not removed from cart");
            
            // Step 7: Navigate to cart
            inventoryPage.clickCartBtn();
            Thread.sleep(2000);
            
            // Step 8: Return to inventory page for footer test
            BrowserFactory.driver.navigate().back();
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 3);
            
            // Step 9: Test social media links
            inventoryPage.clickTwitter();
            Thread.sleep(2000);
            
            // Return to inventory page
            BrowserFactory.driver.get("https://www.saucedemo.com/inventory.html");
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 3);
            
            test.pass("✅ Complete user journey executed successfully");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_30_CompleteUserJourney");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 31)
    public void ITC_31_VerifyBikeLightRemoveFunctionality() {
        test = extent.createTest("ITC_31_VerifyBikeLightRemoveFunctionality - Verify Bike Light Remove");
        try {
            // Ensure we're on inventory page and clean state
            ensureInventoryPageIsLoaded();
            clearAllItemsFromCart();
            Thread.sleep(500);
            
            // Ensure bike light is not in cart initially
            Assert.assertTrue(inventoryPage.isBikeLightAddToCartDisplayed(), "Bike light should show 'Add to cart' initially");
            
            // First add to cart
            inventoryPage.clickBikeLightAddToCart();
            Thread.sleep(500);
            
            boolean removeDisplayed = inventoryPage.isBikeLightRemoveDisplayed();
            boolean removeEnabled = inventoryPage.isBikeLightRemoveEnabled();
            
            Assert.assertTrue(removeDisplayed && removeEnabled, "Bike light remove button is not visible or enabled");
            
            inventoryPage.clickBikeLightRemove();
            Thread.sleep(1000);
            
            boolean addToCartDisplayed = inventoryPage.isBikeLightAddToCartDisplayed();
            Assert.assertTrue(addToCartDisplayed, "Add to cart button did not reappear after removing bike light");
            
            test.pass("✅ Bike light remove functionality is working");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_31_BikeLightRemove");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 32)
    public void ITC_32_VerifyBoltShirtRemoveFunctionality() {
        test = extent.createTest("ITC_32_VerifyBoltShirtRemoveFunctionality - Verify Bolt Shirt Remove");
        try {
            ensureInventoryPageIsLoaded();
            clearAllItemsFromCart();
            Thread.sleep(500);
            
            Assert.assertTrue(inventoryPage.isBoltShirtAddToCartDisplayed(), "Bolt shirt should show 'Add to cart' initially");
            
            inventoryPage.clickBoltShirtAddToCart();
            Thread.sleep(500);
            
            boolean removeDisplayed = inventoryPage.isBoltShirtRemoveDisplayed();
            boolean removeEnabled = inventoryPage.isBoltShirtRemoveEnabled();
            
            Assert.assertTrue(removeDisplayed && removeEnabled, "Bolt shirt remove button is not visible or enabled");
            
            inventoryPage.clickBoltShirtRemove();
            Thread.sleep(1000);
            
            boolean addToCartDisplayed = inventoryPage.isBoltShirtAddToCartDisplayed();
            Assert.assertTrue(addToCartDisplayed, "Add to cart button did not reappear after removing bolt shirt");
            
            test.pass("✅ Bolt shirt remove functionality is working");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_32_BoltShirtRemove");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 33)
    public void ITC_33_VerifyFleeceJacketRemoveFunctionality() {
        test = extent.createTest("ITC_33_VerifyFleeceJacketRemoveFunctionality - Verify Fleece Jacket Remove");
        try {
            ensureInventoryPageIsLoaded();
            clearAllItemsFromCart();
            Thread.sleep(500);
            
            Assert.assertTrue(inventoryPage.isFleeceJacketAddToCartDisplayed(), "Fleece jacket should show 'Add to cart' initially");
            
            inventoryPage.clickFleeceJacketAddToCart();
            Thread.sleep(500);
            
            boolean removeDisplayed = inventoryPage.isFleeceJacketRemoveDisplayed();
            boolean removeEnabled = inventoryPage.isFleeceJacketRemoveEnabled();
            
            Assert.assertTrue(removeDisplayed && removeEnabled, "Fleece jacket remove button is not visible or enabled");
            
            inventoryPage.clickFleeceJacketRemove();
            Thread.sleep(1000);
            
            boolean addToCartDisplayed = inventoryPage.isFleeceJacketAddToCartDisplayed();
            Assert.assertTrue(addToCartDisplayed, "Add to cart button did not reappear after removing fleece jacket");
            
            test.pass("✅ Fleece jacket remove functionality is working");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_33_FleeceJacketRemove");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 34)
    public void ITC_34_VerifyOnesieRemoveFunctionality() {
        test = extent.createTest("ITC_34_VerifyOnesieRemoveFunctionality - Verify Onesie Remove");
        try {
            ensureInventoryPageIsLoaded();
            clearAllItemsFromCart();
            Thread.sleep(500);
            
            Assert.assertTrue(inventoryPage.isOnesieAddToCartDisplayed(), "Onesie should show 'Add to cart' initially");
            
            inventoryPage.clickOnesieAddToCart();
            Thread.sleep(500);
            
            boolean removeDisplayed = inventoryPage.isOnesieRemoveDisplayed();
            boolean removeEnabled = inventoryPage.isOnesieRemoveEnabled();
            
            Assert.assertTrue(removeDisplayed && removeEnabled, "Onesie remove button is not visible or enabled");
            
            inventoryPage.clickOnesieRemove();
            Thread.sleep(1000);
            
            boolean addToCartDisplayed = inventoryPage.isOnesieAddToCartDisplayed();
            Assert.assertTrue(addToCartDisplayed, "Add to cart button did not reappear after removing onesie");
            
            test.pass("✅ Onesie remove functionality is working");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_34_OnesieRemove");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 35)
    public void ITC_35_VerifyRedShirtRemoveFunctionality() {
        test = extent.createTest("ITC_35_VerifyRedShirtRemoveFunctionality - Verify Red Shirt Remove");
        try {
            ensureInventoryPageIsLoaded();
            clearAllItemsFromCart();
            Thread.sleep(500);
            
            Assert.assertTrue(inventoryPage.isRedShirtAddToCartDisplayed(), "Red shirt should show 'Add to cart' initially");
            
            inventoryPage.clickRedShirtAddToCart();
            Thread.sleep(500);
            
            boolean removeDisplayed = inventoryPage.isRedShirtRemoveDisplayed();
            boolean removeEnabled = inventoryPage.isRedShirtRemoveEnabled();
            
            Assert.assertTrue(removeDisplayed && removeEnabled, "Red shirt remove button is not visible or enabled");
            
            inventoryPage.clickRedShirtRemove();
            Thread.sleep(1000);
            
            boolean addToCartDisplayed = inventoryPage.isRedShirtAddToCartDisplayed();
            Assert.assertTrue(addToCartDisplayed, "Add to cart button did not reappear after removing red shirt");
            
            test.pass("✅ Red shirt remove functionality is working");
            DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertInventoryPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("inventory", "ITC_35_RedShirtRemove");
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
    
    
    
    
    
    
    
 // Add this helper method at the beginning of your class
    private void ensureInventoryPageIsLoaded() throws InterruptedException {
        try {
            String currentUrl = BrowserFactory.driver.getCurrentUrl();
            // Check if we're on the inventory page
            if (!currentUrl.contains("inventory.html") && !currentUrl.contains("saucedemo.com/inventory")) {
                BrowserFactory.driver.get("https://www.saucedemo.com/inventory.html");
                Thread.sleep(2000);
            }
            
            // Wait for page elements to be available
            for (int i = 0; i < 5; i++) {
                try {
                    if (inventoryPage.isSwagLabsLogoDisplayed()) {
                        break;
                    }
                } catch (Exception e) {
                    Thread.sleep(1000);
                }
            }
            
        } catch (Exception e) {
            // Fallback: navigate to inventory page
            BrowserFactory.driver.get("https://www.saucedemo.com/inventory.html");
            Thread.sleep(2000);
        }
    }

    private void clearAllItemsFromCart() {
        try {
            Thread.sleep(500); // Initial wait for page stability
            
            // Array of remove button checks and clicks
            boolean[] removeChecks = {
                safeRemoveClick("Backpack"),
                safeRemoveClick("BikeLigth"), 
                safeRemoveClick("BoltShirt"),
                safeRemoveClick("FleeceJacket"),
                safeRemoveClick("Onesie"),
                safeRemoveClick("RedShirt")
            };
            
            // Wait for all remove operations to complete
            Thread.sleep(1000);
            
        } catch (Exception e) {
            System.out.println("Note: Could not remove some items - they may not be in cart: " + e.getMessage());
        }
    }

    private boolean safeRemoveClick(String product) {
        try {
            switch (product) {
                case "Backpack":
                    if (inventoryPage.isBackpackRemoveDisplayed()) {
                        inventoryPage.clickBackpackRemove();
                        Thread.sleep(400);
                        return true;
                    }
                    break;
                case "BikeLigth":
                    if (inventoryPage.isBikeLightRemoveDisplayed()) {
                        inventoryPage.clickBikeLightRemove();
                        Thread.sleep(400);
                        return true;
                    }
                    break;
                case "BoltShirt":
                    if (inventoryPage.isBoltShirtRemoveDisplayed()) {
                        inventoryPage.clickBoltShirtRemove();
                        Thread.sleep(400);
                        return true;
                    }
                    break;
                case "FleeceJacket":
                    if (inventoryPage.isFleeceJacketRemoveDisplayed()) {
                        inventoryPage.clickFleeceJacketRemove();
                        Thread.sleep(400);
                        return true;
                    }
                    break;
                case "Onesie":
                    if (inventoryPage.isOnesieRemoveDisplayed()) {
                        inventoryPage.clickOnesieRemove();
                        Thread.sleep(400);
                        return true;
                    }
                    break;
                case "RedShirt":
                    if (inventoryPage.isRedShirtRemoveDisplayed()) {
                        inventoryPage.clickRedShirtRemove();
                        Thread.sleep(400);
                        return true;
                    }
                    break;
            }
        } catch (Exception e) {
            System.out.println("Could not remove " + product + ": " + e.getMessage());
        }
        return false;
    }

}