package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import driver.DriverFactory;
import io.qameta.allure.Allure;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import listeners.AllureTestListener;
import pages.HomePage;
import pages.LoginPage;
import pages.MyaccountPage;

@Listeners({AllureTestListener.class})
public class LoginTest extends BaseTest{
	
	HomePage hp;
	LoginPage lp;
	MyaccountPage mp;
	@BeforeMethod
	public void objInt()
	{
		hp=new HomePage(DriverFactory.getDriver());
		lp=new LoginPage(DriverFactory.getDriver());
		mp=new MyaccountPage(DriverFactory.getDriver());
		
	}
	@Step("Verify login with Invalid")
	@Test(priority=2)
	@Severity(SeverityLevel.CRITICAL)
	public void verifyLoginWithInvalidCredential() throws InterruptedException
	{
		hp.clicLogin();
		Allure.step("Entering invalid credentials");
		lp.enterUsername("testuser");
		lp.enterPassword("password");
		lp.clickLogin();
		
		//getting error message
		String errorMsg=lp.getError();
		Allure.step("Error message displays"+errorMsg);
		Assert.assertTrue(errorMsg.toLowerCase().contains("incorrect"), "No Error message Displayed");
		System.out.println(errorMsg);
		
		//comparing title
		String title=DriverFactory.getDriver().getTitle();;
		Assert.assertEquals(title, "My Account");//set as fail
	}
	@Step("Verify login with valid")
	@Test(priority=1)
	@Severity(SeverityLevel.BLOCKER)
	public void verifyLoginWithValid() throws InterruptedException
	{
		hp.clicLogin();
		Allure.step("Entering valid credentials");
		lp.enterUsername("ssss1994");
		lp.enterPassword("suku@1994");
		lp.clickLogin();
		Thread.sleep(2000);
		String title=DriverFactory.getDriver().getTitle();;
		Assert.assertEquals(title, "My Account");
		
		//with heading
		
		boolean status=mp.myAcntExist();
		Assert.assertTrue(status,"Account does not exist");
		mp.clickLogout();
		
		
	}
	
}
