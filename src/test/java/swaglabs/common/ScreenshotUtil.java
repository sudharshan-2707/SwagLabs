package swaglabs.common;


import org.openqa.selenium.*;
import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

   
    public static String takeScreenshot(String folderName, String methodName) {
    	String timeStamp=new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
    	String screenShotDir=System.getProperty("user.dir")+File.separator+"screenshots"+File.separator+folderName;
    	new File(screenShotDir).mkdirs();
    	String filepath=screenShotDir+File.separator+methodName+"_"+timeStamp+".png";
    	
    	
    	try {
    		TakesScreenshot ts=(TakesScreenshot)BrowserFactory.driver;
        	File src=ts.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File(filepath));
			System.out.println("✅ Screenshot saved at: " + filepath);
		} catch (IOException e) {
			System.err.println("❌ Screenshot failed: " + e.getMessage());
		}
    	return filepath;
    	
    }
}
