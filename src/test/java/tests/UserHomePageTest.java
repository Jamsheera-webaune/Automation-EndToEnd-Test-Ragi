package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTest;
import driver.DriverFactory;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Step;
import listeners.AllureTestListener;
import pages.HomePage;
import pages.LoginPage;
import pages.MyaccountPage;
import utils.AllureUtils;

@Listeners({AllureTestListener.class})
public class UserHomePageTest extends BaseTest{
	
	
	HomePage hp;
	LoginPage lp;
	MyaccountPage mp;
	
	String validUsername="ssss1994";
	String validPassword="suku@1994";
	
	@BeforeMethod
	public void objInit()
	{
		hp=new HomePage(DriverFactory.getDriver());
		lp=new LoginPage(DriverFactory.getDriver());
		mp=new MyaccountPage(DriverFactory.getDriver());	
		
		
		
		//user login
		hp.clicLogin();
		lp.enterUsername(validUsername);
		lp.enterPassword(validPassword);
		lp.clickLogin();
	}
	
	@Step("Verify Bsic UI elements in user Home")
	@Test
	@Severity(SeverityLevel.MINOR)
	public void VerifyUIElements() throws InterruptedException
	{
		AllureUtils.log("Checking basic UI elements on user home");
		
		SoftAssert soft=new SoftAssert();
		soft.assertTrue(mp.isLogoDisplay(),"Logo not found");
		AllureUtils.log("Logo display status: "+mp.isLogoDisplay());
		soft.assertTrue(mp.isProfileNameExist(), "Name not found");
		AllureUtils.log("Profile Name display status: "+mp.isProfileNameExist());
		soft.assertTrue(mp.isCartDisplays(), "Cart icon not found");
		AllureUtils.log("Cart icon Display status: "+mp.isCartDisplays());
		soft.assertTrue(mp.isCheckoutdisplays(), "Checkout option not found");
		AllureUtils.log("Checkout option Display status: "+mp.isCheckoutdisplays());
		soft.assertAll();
		
	}
	
	

}
