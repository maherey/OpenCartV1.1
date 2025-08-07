package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC002_LoginTest extends BaseClass{
	@Test(groups={"Sanity","Master"})
	public void verifyLogin() {
		//logger.info("****Starting TC002_LoginTest");
		try {
		//HomePage
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		//LoginPage
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("username"));
		lp.setPass(p.getProperty("password"));
		lp.Loginclick();
		//MyAccount
		MyAccountPage mcp=new MyAccountPage(driver);
		boolean targetPage=mcp.isMyAccountPageExists();
		Assert.assertTrue(targetPage);
		}
		catch(Exception e) {
			Assert.fail("Failed");
		}
		
	//	logger.info("****Test finished");
		
	}
	
	
}
