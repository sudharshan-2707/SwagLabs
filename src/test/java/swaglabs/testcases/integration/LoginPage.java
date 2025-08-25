package swaglabs.testcases.integration;

import java.util.List;

import org.openqa.selenium.By;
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
import swaglabs.common.ExcelUtil;
import swaglabs.common.ExtentManager;
import swaglabs.common.ImplicitWaitUtil;
import swaglabs.common.ScreenshotUtil;
import swaglabs.elements.LoginPageElements;

public class LoginPage {
	
    ExtentReports extent;
    ExtentTest test;
    LoginPageElements login;

    @BeforeSuite
    @Parameters("browser")
    public void driverSetup(String browser) {
        ExtentManager.setBrowserName(browser);
        DBManager.initDB();
        extent = ExtentManager.getInstance("LoginPage");
        BrowserFactory.driverSetup(browser);
        BrowserFactory.driver.manage().window().maximize();
    }

    @BeforeClass
    public void verifyPageOpen() {
        BrowserFactory.driver.get("https://www.saucedemo.com/");
        login = new LoginPageElements(BrowserFactory.driver); 
    }

    @Test
    public void ITC_01_isDisplayed1() {
        test = extent.createTest("ITC_1_isDisplayed1 - Verify Title and Username Field");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);
            
            boolean title_visible = login.pageTitle();
            boolean username_visible = login.userName();

            Assert.assertTrue(title_visible && username_visible, "Title or Username field is not visible");
            test.pass("✅ Title and Username field are displayed successfully");
            DBManager.insertTestDetails(test.getModel().getName(), "Passed");

        } catch (Exception e) {
        	DBManager.insertTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("login", "ITC_01_isDisplayed01");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());

        }
    }

    @Test
    public void ITC_02_isDisplayed2() {
        test = extent.createTest("ITC_2_isDisplayed2 - Verify Title and Password Field");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);

            boolean title_visible = login.pageTitle();
            boolean password_visible = login.passWord();

            Assert.assertTrue(title_visible && password_visible, "Title or Password field is not visible");
            test.pass("✅ Title and Password field are displayed successfully");
            DBManager.insertTestDetails(test.getModel().getName(), "Passed");

        } catch (Exception e) {
        	DBManager.insertTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("login", "ITC_2_isDisplayed2");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test
    public void ITC_03_isDisplayed3() {
        test = extent.createTest("ITC_3_isDisplayed3 - Verify Title and Login-button");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);

            boolean title_visible = login.pageTitle();
            boolean login_button_visible = login.loginButton();

            Assert.assertTrue(title_visible && login_button_visible, "Title or login-button is not visible");
            test.pass("✅ Title and Login Button are displayed successfully");
            DBManager.insertTestDetails(test.getModel().getName(), "Passed");

        } catch (Exception e) {
        	DBManager.insertTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("login", "ITC_3_isDisplayed3");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test
    public void ITC_04_isDisplayed4() {
        test = extent.createTest("ITC_4_isDisplayed4 - Verify Username and Password");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);

            boolean username_visible = login.passWord();
            boolean password_visible = login.passWord();

            Assert.assertTrue(password_visible && username_visible, "Username or Password is not visible");
            test.pass("✅ Username and Password field are displayed successfully");
            DBManager.insertTestDetails(test.getModel().getName(), "Passed");

        } catch (Exception e) {
        	DBManager.insertTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("login", "ITC_4_isDisplayed4");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test
    public void ITC_05_isDisplayed5() {
        test = extent.createTest("ITC_5_isDisplayed5 - Verify Username and Login Button");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);

            boolean username_visible = login.userName();
            boolean login_button_visible = login.loginButton();

            Assert.assertTrue(login_button_visible && username_visible, "Username or login Button is not visible");
            test.pass("✅ Username and login Button are displayed successfully");
            DBManager.insertTestDetails(test.getModel().getName(), "Passed");

        } catch (Exception e) {
        	DBManager.insertTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("login", "ITC_5_isDisplayed5");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }

    @Test
    public void ITC_06_isDisplayed6() {
        test = extent.createTest("ITC_6_isDisplayed6 - Verify Password and Login Button");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);

            boolean password_visible = login.passWord();
            boolean login_button_visible = login.loginButton();

            Assert.assertTrue(login_button_visible && password_visible, "Password or login Button is not visible");
            test.pass("✅ Password and login Button are displayed successfully");
            DBManager.insertTestDetails(test.getModel().getName(), "Passed");

        } catch (Exception e) {
        	DBManager.insertTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("login", "ITC_6_isDisplayed6");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    @Test
    public void ITC_07_isDisplayed7() {
        test = extent.createTest("ITC_7_isDisplayed7 - Verify Title, Username and Password Field");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);
            boolean title_visible = login.pageTitle();
            boolean username_visible = login.userName();
            boolean password_visible = login.passWord();

            Assert.assertTrue(title_visible && password_visible && username_visible, "Title, Username or Password is not visible");
            test.pass("✅ Title, Username and Password are displayed successfully");
            DBManager.insertTestDetails(test.getModel().getName(), "Passed");

        } catch (Exception e) {
        	DBManager.insertTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("login", "ITC_7_isDisplayed7");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    
    @Test
    public void ITC_08_isDisplayed8() {
        test = extent.createTest("ITC_8_isDisplayed8 - Verify Title, Username and Login Button");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);
            boolean title_visible = login.pageTitle();
            boolean username_visible = login.userName();
            boolean login_button_visible = login.loginButton();

            Assert.assertTrue(title_visible && login_button_visible && username_visible, "Title, Username or Login Button is not visible");
            test.pass("✅ Title, Username and Login Button are displayed successfully");
            DBManager.insertTestDetails(test.getModel().getName(), "Passed");

        } catch (Exception e) {
        	DBManager.insertTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("login", "ITC_8_isDisplayed8");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    @Test
    public void ITC_09_isDisplayed9() {
        test = extent.createTest("ITC_9_isDisplayed9 - Verify Title, Password and Login Button");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);
            boolean title_visible = login.pageTitle();
            boolean password_visible = login.passWord();
            boolean login_button_visible = login.loginButton();

            Assert.assertTrue(title_visible && login_button_visible && password_visible, "Title, Password or Login Button is not visible");
            test.pass("✅ Title, Password and Login Button are displayed successfully");
            DBManager.insertTestDetails(test.getModel().getName(), "Passed");

        } catch (Exception e) {
        	DBManager.insertTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("login", "ITC_9_isDisplayed9");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    @Test
    public void ITC_10_isDisplayed10() {
        test = extent.createTest("ITC_10_isDisplayed10 - Verify Username, Password and Login Button");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);
            boolean username_visible = login.userName();
            boolean password_visible = login.passWord();
            boolean login_button_visible = login.loginButton();

            Assert.assertTrue(username_visible  && login_button_visible && password_visible, "Username, Password or Login Button is not visible");
            test.pass("✅ Username, Password and Login Button are displayed successfully");
            DBManager.insertTestDetails(test.getModel().getName(), "Passed");

        } catch (Exception e) {
        	DBManager.insertTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("login", "ITC_10_isDisplayed10");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    @Test
    public void ITC_11_isDisplayed11() {
        test = extent.createTest("ITC_11_isDisplayed11 - Verify Title, Username, Password and Login Button");
        try {
            ImplicitWaitUtil.applyImplicitWait(BrowserFactory.driver, 10);
            boolean title_visible = login.pageTitle();
            boolean username_visible = login.userName();
            boolean password_visible = login.passWord();
            boolean login_button_visible = login.loginButton();
         
            Assert.assertTrue(title_visible && username_visible  && login_button_visible && password_visible, "Title,Username, Password or Login Button is not visible");
            test.pass("✅ Title,Username, Password and Login Button are displayed successfully");
            DBManager.insertTestDetails(test.getModel().getName(), "Passed");

        } catch (Exception e) {
        	DBManager.insertTestDetails(test.getModel().getName(), "Failed");
            ScreenshotUtil.takeScreenshot("login", "ITC_11_isDisplayed11");
            test.fail("❌ Test failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
    }
    
    @Test
    public void loginDataDrivenTest() throws Exception {
        String excelPath = "C:\\Java\\svaglabs\\Excel\\Login\\LoginData.xlsx";
        List<String[]> testData = ExcelUtil.readExcel(excelPath);

        for (String[] data : testData) {
            String scenario = data[0];
            String username = data[1];
            String password = data[2];

            test = extent.createTest("Scenario: " + scenario);

            try {
                // Refresh page for every test
                BrowserFactory.driver.get("https://www.saucedemo.com/");

                // Perform login
                login.enterUsername(username);
                login.enterPassword(password);
                login.clickLogin();

                String currentUrl = BrowserFactory.driver.getCurrentUrl();

                if (currentUrl.contains("inventory.html")) {
                    // ✅ Case: Valid login
                    test.pass("✅ Login successful for: " + scenario);
                    DBManager.insertValidLogin(username, password);
                    DBManager.insertTestDetails(scenario, "Passed");

                    // Logout to reset state
                    BrowserFactory.driver.findElement(By.id("react-burger-menu-btn")).click();
                    Thread.sleep(500);
                    BrowserFactory.driver.findElement(By.id("logout_sidebar_link")).click();

                } else {
                    // On login page → could be either invalid login or issue
                    boolean errorDisplayed = BrowserFactory.driver.findElements(By.cssSelector("h3[data-test='error']")).size() > 0;

                    if (errorDisplayed) {
                        // ✅ Correct behavior: invalid login blocked
                        String errorMsg = BrowserFactory.driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
                        ScreenshotUtil.takeScreenshot("login", scenario.replace(" ", "_"));
                        test.pass("✅ Application blocked invalid login for: " + scenario + " | Error: " + errorMsg);
                        DBManager.insertInvalidLogin(username, password);
                        DBManager.insertTestDetails(scenario, "Passed");
                    } else {
                        // ❌ Unexpected → invalid login but no error
                        ScreenshotUtil.takeScreenshot("login", scenario.replace(" ", "_"));
                        test.fail("❌ Unexpected behavior for: " + scenario + " | No error message, but login not successful");
                        DBManager.insertTestDetails(scenario, "Failed");
                        Assert.fail("Invalid login did not show error message");
                    }
                }

            } catch (Exception e) {
                ScreenshotUtil.takeScreenshot("login", scenario.replace(" ", "_"));
                test.fail("❌ Exception in " + scenario + ": " + e.getMessage());
                DBManager.insertTestDetails(scenario, "Failed");
                Assert.fail(e.getMessage());
            }

            // ✅ Wait 5 seconds before running the next test case
            Thread.sleep(5000);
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
