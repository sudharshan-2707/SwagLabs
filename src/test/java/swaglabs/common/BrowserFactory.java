package swaglabs.common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class BrowserFactory {
	public static WebDriver driver;
	
    public static void driverSetup(String browserName) {
        System.out.println("Opening browser: " + browserName);
        if(browserName.equalsIgnoreCase("chrome")) {
        	System.setProperty("webdriver.chrome.driver", "C:\\Java\\svaglabs\\Driver\\chromedriver.exe");
        	driver=new ChromeDriver();
        }
        else if(browserName.equalsIgnoreCase("edge")) {
        	System.setProperty("webdriver.edge.driver", "C:\\Java\\svaglabs\\Driver\\msedgedriver.exe");
        	driver=new EdgeDriver();
        }
        else {
        	System.err.println("Invalid Browser name: "+browserName);
        }
       }
		
        
}

