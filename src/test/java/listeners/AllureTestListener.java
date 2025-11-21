package listeners;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import driver.DriverFactory;
import io.qameta.allure.Attachment;
import io.qameta.allure.testng.AllureTestNg;

public class AllureTestListener implements ITestListener {
	
	 @Attachment(value = "Failure Screenshot", type = "image/png")
	    public byte[] saveScreenshot() {
	        try {
	            return ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
	        } catch (Exception e) {
	            System.out.println("Screenshot capture failed: " + e.getMessage());
	            return null;
	        }
	    }

	    @Attachment(value = "Failure Log", type = "text/plain")
	    public String saveFailureLog(String message) {
	        return message;
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {
	        System.out.println("FAILURE DETECTED — Adding screenshot...");

	        saveScreenshot();   // <-- The important one
	        saveFailureLog(result.getThrowable().toString());
	    }


}
