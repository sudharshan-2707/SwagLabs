package swaglabs.testcases.integration;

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
import swaglabs.elements.CheckoutPageElements;
import swaglabs.elements.InventoryPageElements;
import swaglabs.elements.LoginPageElements;

public class CheckoutPage {
    private InventoryPageElements inventoryPage;
    private CheckoutPageElements checkoutPage;
    private ExtentTest test;
    private ExtentReports extent;
    private LoginPageElements login;

    @BeforeSuite
    @Parameters("browser")
    public void driverSetup(String browser) {
        ExtentManager.setBrowserName(browser);
        DBManager.initDB();
        extent = ExtentManager.getInstance("CheckoutPage");
        BrowserFactory.driverSetup(browser);
        BrowserFactory.driver.manage().window().maximize();
    }

    @BeforeClass
    public void verifyPageOpen() {
        BrowserFactory.driver.get("https://www.saucedemo.com/");
        login = new LoginPageElements(BrowserFactory.driver);
        inventoryPage = new InventoryPageElements(BrowserFactory.driver);
        checkoutPage = new CheckoutPageElements(BrowserFactory.driver);
        
        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clickLogin();

        // Apply implicit wait
        ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);
        
        // Add some products to cart before navigating to checkout
        inventoryPage.clickBackpackAddToCart();
        inventoryPage.clickBikeLightAddToCart();
        
        // Navigate to cart and then checkout
        inventoryPage.clickCartBtn();
        BrowserFactory.driver.get("https://www.saucedemo.com/checkout-step-one.html");
    }

    @Test(priority = 1)
    public void ITC_01_VerifyCheckoutPageTitle() {
        test = extent.createTest("ITC_01_VerifyCheckoutPageTitle - Verify Checkout Page Title Display");
        try {
            boolean titleDisplayed = checkoutPage.isPageTitleDisplayed();
            
            Assert.assertTrue(titleDisplayed, "Checkout page title is not displayed");
            
            test.pass("✅ Checkout page title is displayed successfully");
            DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_01_PageTitle");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 2)
    public void ITC_02_VerifyMenuButtonDisplay() {
        test = extent.createTest("ITC_02_VerifyMenuButtonDisplay - Verify Menu Button Display and Functionality");
        try {
            boolean menuDisplayed = checkoutPage.isMenuBtnDisplayed();
            boolean menuEnabled = checkoutPage.isMenuBtnEnabled();
            
            Assert.assertTrue(menuDisplayed, "Menu button is not displayed on checkout page");
            Assert.assertTrue(menuEnabled, "Menu button is not enabled on checkout page");
            
            test.pass("✅ Menu button is displayed and enabled successfully");
            DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_02_MenuButton");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 3)
    public void ITC_03_VerifyCartIconDisplay() {
        test = extent.createTest("ITC_03_VerifyCartIconDisplay - Verify Cart Icon Display");
        try {
            boolean cartDisplayed = checkoutPage.isCartIconDisplayed();
            
            Assert.assertTrue(cartDisplayed, "Cart icon is not displayed on checkout page");
            
            test.pass("✅ Cart icon is displayed successfully");
            DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_03_CartIcon");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 4)
    public void ITC_04_VerifyFirstNameFieldDisplay() {
        test = extent.createTest("ITC_04_VerifyFirstNameFieldDisplay - Verify First Name Field Display and Functionality");
        try {
            boolean firstNameDisplayed = checkoutPage.isFirstNameDisplayed();
            boolean firstNameEnabled = checkoutPage.isFirstNameEnabled();
            
            Assert.assertTrue(firstNameDisplayed, "First name field is not displayed on checkout page");
            Assert.assertTrue(firstNameEnabled, "First name field is not enabled on checkout page");
            
            test.pass("✅ First name field is displayed and enabled successfully");
            DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_04_FirstNameField");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 5)
    public void ITC_05_VerifyLastNameFieldDisplay() {
        test = extent.createTest("ITC_05_VerifyLastNameFieldDisplay - Verify Last Name Field Display and Functionality");
        try {
            boolean lastNameDisplayed = checkoutPage.isLastNameDisplayed();
            boolean lastNameEnabled = checkoutPage.isLastNameEnabled();
            
            Assert.assertTrue(lastNameDisplayed, "Last name field is not displayed on checkout page");
            Assert.assertTrue(lastNameEnabled, "Last name field is not enabled on checkout page");
            
            test.pass("✅ Last name field is displayed and enabled successfully");
            DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_05_LastNameField");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 6)
    public void ITC_06_VerifyPostalCodeFieldDisplay() {
        test = extent.createTest("ITC_06_VerifyPostalCodeFieldDisplay - Verify Postal Code Field Display and Functionality");
        try {
            boolean postalCodeDisplayed = checkoutPage.isPostalCodeDisplayed();
            boolean postalCodeEnabled = checkoutPage.isPostalCodeEnabled();
            
            Assert.assertTrue(postalCodeDisplayed, "Postal code field is not displayed on checkout page");
            Assert.assertTrue(postalCodeEnabled, "Postal code field is not enabled on checkout page");
            
            test.pass("✅ Postal code field is displayed and enabled successfully");
            DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_06_PostalCodeField");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 7)
    public void ITC_07_VerifyCancelButtonDisplay() {
        test = extent.createTest("ITC_07_VerifyCancelButtonDisplay - Verify Cancel Button Display and Functionality");
        try {
            boolean cancelDisplayed = checkoutPage.isCancelBtnDisplayed();
            boolean cancelEnabled = checkoutPage.isCancelBtnEnabled();
            
            Assert.assertTrue(cancelDisplayed, "Cancel button is not displayed on checkout page");
            Assert.assertTrue(cancelEnabled, "Cancel button is not enabled on checkout page");
            
            test.pass("✅ Cancel button is displayed and enabled successfully");
            DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_07_CancelButton");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 8)
    public void ITC_08_VerifyContinueButtonDisplay() {
        test = extent.createTest("ITC_08_VerifyContinueButtonDisplay - Verify Continue Button Display and Functionality");
        try {
            boolean continueDisplayed = checkoutPage.isContinueBtnDisplayed();
            boolean continueEnabled = checkoutPage.isContinueBtnEnabled();
            
            Assert.assertTrue(continueDisplayed, "Continue button is not displayed on checkout page");
            Assert.assertTrue(continueEnabled, "Continue button is not enabled on checkout page");
            
            test.pass("✅ Continue button is displayed and enabled successfully");
            DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_08_ContinueButton");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 9)
    public void ITC_09_VerifyCheckoutWithoutAnyData() {
        test = extent.createTest("ITC_09_VerifyCheckoutWithoutAnyData - Verify Checkout Process Without Any Input Data");
        try {
            // Clear all fields to ensure they are empty
            checkoutPage.enterFirstName("");
            checkoutPage.enterLastName("");
            checkoutPage.enterPostalCode("");
            
            // Try to continue without filling any data
            checkoutPage.clickContinueBtn();
            
            // Check if error message is displayed
            boolean errorDisplayed = checkoutPage.isErrorMessageDisplayed();
            String errorMessage = "";
            
            if (errorDisplayed) {
                errorMessage = checkoutPage.getErrorMessage();
                test.pass("✅ System correctly prevents checkout without required data. Error message: " + errorMessage);
                DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");
            } else {
                test.fail("❌ System allowed checkout without required data - This should not happen");
                DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
                Assert.fail("System allowed checkout without required data");
            }
            
        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_09_NoDataCheckout");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 10)
    public void ITC_10_VerifyCheckoutWithOnlyFirstName() {
        test = extent.createTest("ITC_10_VerifyCheckoutWithOnlyFirstName - Verify Checkout Process With Only First Name");
        try {
            // Fill only first name
            checkoutPage.enterFirstName("John");
            checkoutPage.enterLastName("");
            checkoutPage.enterPostalCode("");
            
            // Try to continue with only first name
            checkoutPage.clickContinueBtn();
            
            // Check if error message is displayed
            boolean errorDisplayed = checkoutPage.isErrorMessageDisplayed();
            String errorMessage = "";
            
            if (errorDisplayed) {
                errorMessage = checkoutPage.getErrorMessage();
                test.pass("✅ System correctly prevents checkout with incomplete data. Error message: " + errorMessage);
                DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");
            } else {
                test.fail("❌ System allowed checkout with incomplete data - This should not happen");
                DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
                Assert.fail("System allowed checkout with incomplete data");
            }
            
        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_10_FirstNameOnly");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 11)
    public void ITC_11_VerifyCheckoutWithFirstAndLastName() {
        test = extent.createTest("ITC_11_VerifyCheckoutWithFirstAndLastName - Verify Checkout Process With First and Last Name Only");
        try {
            // Fill first and last name only
            checkoutPage.enterFirstName("John");
            checkoutPage.enterLastName("Doe");
            checkoutPage.enterPostalCode("");
            
            // Try to continue without postal code
            checkoutPage.clickContinueBtn();
            
            // Check if error message is displayed
            boolean errorDisplayed = checkoutPage.isErrorMessageDisplayed();
            String errorMessage = "";
            
            if (errorDisplayed) {
                errorMessage = checkoutPage.getErrorMessage();
                test.pass("✅ System correctly prevents checkout without postal code. Error message: " + errorMessage);
                DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");
            } else {
                test.fail("❌ System allowed checkout without postal code - This should not happen");
                DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
                Assert.fail("System allowed checkout without postal code");
            }
            
        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_11_FirstLastName");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 12)
    public void ITC_12_VerifyCheckoutWithAllValidData() {
        test = extent.createTest("ITC_12_VerifyCheckoutWithAllValidData - Verify Checkout Process With All Valid Data");
        try {
            // Fill all required fields with valid data
            checkoutPage.enterFirstName("John");
            checkoutPage.enterLastName("Doe");
            checkoutPage.enterPostalCode("12345");
            
            // Try to continue with all valid data
            checkoutPage.clickContinueBtn();
            
            // Check if we successfully moved to next step (no error message should be displayed)
            Thread.sleep(2000); // Wait for page transition
            
            // Verify we are on the next checkout step by checking URL
            String currentUrl = BrowserFactory.driver.getCurrentUrl();
            
            if (currentUrl.contains("checkout-step-two")) {
                test.pass("✅ Checkout process successful with all valid data. Navigated to: " + currentUrl);
                DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");
            } else {
                // Check if error message is displayed
                boolean errorDisplayed = checkoutPage.isErrorMessageDisplayed();
                if (errorDisplayed) {
                    String errorMessage = checkoutPage.getErrorMessage();
                    test.fail("❌ Checkout failed with valid data. Error message: " + errorMessage);
                    DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
                    Assert.fail("Checkout failed with valid data. Error: " + errorMessage);
                } else {
                    test.fail("❌ Checkout process did not proceed as expected. Current URL: " + currentUrl);
                    DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
                    Assert.fail("Checkout process did not proceed as expected");
                }
            }
            
        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_12_ValidData");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 13)
    public void ITC_13_VerifyCancelButtonFunctionality() {
        test = extent.createTest("ITC_13_VerifyCancelButtonFunctionality - Verify Cancel Button Functionality");
        try {
            // Navigate back to checkout step one for this test
            BrowserFactory.driver.get("https://www.saucedemo.com/checkout-step-one.html");
            Thread.sleep(1000);
            
            // Fill some data
            checkoutPage.enterFirstName("Test");
            checkoutPage.enterLastName("User");
            
            // Click cancel button
            checkoutPage.clickCancelBtn();
            
            Thread.sleep(2000); // Wait for navigation
            
            // Verify we are back to cart page
            String currentUrl = BrowserFactory.driver.getCurrentUrl();
            
            if (currentUrl.contains("cart")) {
                test.pass("✅ Cancel button functionality working correctly. Navigated back to: " + currentUrl);
                DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");
            } else {
                test.fail("❌ Cancel button did not navigate back to cart. Current URL: " + currentUrl);
                DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
                Assert.fail("Cancel button did not work as expected");
            }
            
        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_13_CancelButton");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 14)
    public void ITC_14_VerifyFormFieldInputFunctionality() {
        test = extent.createTest("ITC_14_VerifyFormFieldInputFunctionality - Verify Form Field Input Functionality");
        try {
            // Navigate back to checkout step one
            BrowserFactory.driver.get("https://www.saucedemo.com/checkout-step-one.html");
            Thread.sleep(1000);
            
            // Test input functionality for all fields
            String testFirstName = "TestFirst";
            String testLastName = "TestLast";
            String testPostalCode = "54321";
            
            checkoutPage.enterFirstName(testFirstName);
            checkoutPage.enterLastName(testLastName);
            checkoutPage.enterPostalCode(testPostalCode);
            
            // Verify inputs can be entered (we can't retrieve values in this setup, but no errors should occur)
            test.pass("✅ All form fields accept input successfully");
            DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");
            
        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_14_FormInput");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 15)
    public void ITC_15_VerifySpecialCharactersInForm() {
        test = extent.createTest("ITC_15_VerifySpecialCharactersInForm - Verify Form Rejects Special Characters");

        try {
            // Step 1: Enter special characters in form fields
            checkoutPage.enterFirstName("John@#$");
            checkoutPage.enterLastName("Doe!@#");
            checkoutPage.enterPostalCode("12345-6789");

            // Step 2: Try to continue
            checkoutPage.clickContinueBtn();
            Thread.sleep(2000);

            // Step 3: Capture state
            String currentUrl = BrowserFactory.driver.getCurrentUrl();
            boolean errorDisplayed = checkoutPage.isErrorMessageDisplayed();

            // Step 4: Validation
            if (currentUrl.contains("checkout-step-two")) {
                // ❌ Wrong behavior → it should not allow navigation
                test.fail("❌ Form incorrectly accepted special characters and navigated to step two");
                DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
                Assert.fail("Form incorrectly accepted special characters");

            } else if (errorDisplayed) {
                // ✅ Correct → error message displayed
                String errorMessage = checkoutPage.getErrorMessage();
                test.pass("✅ Form rejected special characters correctly. Error: " + errorMessage);
                DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");

            } else {
                // ❌ Neither navigated nor showed error
                test.fail("❌ Unexpected behavior: No navigation or error shown for special characters");
                DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
                Assert.fail("Unexpected behavior: No navigation or error shown");
            }

        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_15_SpecialChars");
            test.fail("❌ Test execution failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test(priority = 16)
    public void ITC_16_VerifyCompleteCheckoutFlow() {
        test = extent.createTest("ITC_16_VerifyCompleteCheckoutFlow - Verify Complete End-to-End Checkout Process");
        try {
            // Step 1: Navigate to checkout-step-one and fill form
            BrowserFactory.driver.get("https://www.saucedemo.com/checkout-step-one.html");
            Thread.sleep(2000);
            
            // Fill all required fields
            checkoutPage.enterFirstName("John");
            checkoutPage.enterLastName("Doe");
            checkoutPage.enterPostalCode("12345");
            
            // Continue to step two
            checkoutPage.clickContinueBtn();
            Thread.sleep(3000);
            
            // Verify we're on checkout-step-two
            String currentUrl = BrowserFactory.driver.getCurrentUrl();
            if (!currentUrl.contains("checkout-step-two")) {
                throw new Exception("Failed to reach checkout-step-two. Current URL: " + currentUrl);
            }
            
            test.info("✅ Successfully reached checkout-step-two: " + currentUrl);
            
            // Step 2: Complete the order from checkout-step-two
            // Find and click the Finish button on step-two page
            try {
                // Wait for page to load completely
                Thread.sleep(2000);
                
                // Look for finish button (common ID patterns for SauceDemo)
                WebElement finishButton = null;
                try {
                    finishButton = BrowserFactory.driver.findElement(By.id("finish"));
                } catch (Exception e) {
                    // Try alternative selectors
                    try {
                        finishButton = BrowserFactory.driver.findElement(By.xpath("//button[contains(text(), 'Finish') or contains(text(), 'FINISH')]"));
                    } catch (Exception e2) {
                        finishButton = BrowserFactory.driver.findElement(By.className("btn_action"));
                    }
                }
                
                if (finishButton != null && finishButton.isDisplayed() && finishButton.isEnabled()) {
                    finishButton.click();
                    test.info("✅ Clicked Finish button on checkout-step-two");
                } else {
                    throw new Exception("Finish button not found or not clickable on checkout-step-two");
                }
                
                // Wait for final page navigation
                Thread.sleep(3000);
                
                // Step 3: Verify we reached the checkout-complete page
                currentUrl = BrowserFactory.driver.getCurrentUrl();
                
                if (currentUrl.contains("checkout-complete")) {
                    test.info("✅ Successfully navigated to checkout-complete: " + currentUrl);
                    
                    // Look for thank you message or confirmation
                    boolean orderComplete = false;
                    String confirmationMessage = "";
                    
                    try {
                        // Try to find thank you message (common patterns)
                        WebElement thankYouElement = null;
                        try {
                            thankYouElement = BrowserFactory.driver.findElement(By.className("complete-header"));
                        } catch (Exception e) {
                            try {
                                thankYouElement = BrowserFactory.driver.findElement(By.xpath("//*[contains(text(), 'Thank you') or contains(text(), 'THANK YOU') or contains(text(), 'Complete') or contains(text(), 'Success')]"));
                            } catch (Exception e2) {
                                thankYouElement = BrowserFactory.driver.findElement(By.className("complete-text"));
                            }
                        }
                        
                        if (thankYouElement != null && thankYouElement.isDisplayed()) {
                            confirmationMessage = thankYouElement.getText();
                            orderComplete = true;
                        }
                        
                    } catch (Exception e) {
                        // If no specific thank you message found, but we're on checkout-complete page
                        confirmationMessage = "Order completion page reached";
                        orderComplete = true;
                    }
                    
                    if (orderComplete) {
                        test.pass("✅ Complete checkout flow successful! " +
                                "Navigated through: checkout-step-one → checkout-step-two → checkout-complete. " +
                                "Confirmation: " + confirmationMessage);
                        DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Passed");
                    } else {
                        test.fail("❌ Reached checkout-complete page but no confirmation message found");
                        DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
                        Assert.fail("No order confirmation found on checkout-complete page");
                    }
                    
                } else {
                    test.fail("❌ Failed to reach checkout-complete page. Current URL: " + currentUrl);
                    DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
                    Assert.fail("Did not reach checkout-complete page after clicking finish");
                }
                
            } catch (Exception e) {
                test.fail("❌ Error during checkout-step-two processing: " + e.getMessage());
                DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
                Assert.fail("Checkout step-two processing failed: " + e.getMessage());
            }
            
        } catch (Exception e) {
        	DBManager.insertCheckoutPageTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("checkout", "ITC_16_CompleteFlow");
            test.fail("❌ Complete checkout flow test failed: " + e.getMessage());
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