package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass{

	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class, groups="DataDriven")//getting dataaProvider from different class:
	public void verify_loginDDT(String username,String password,String res) {
		
		logger.info("****Starting TC003_LoginDDT************");
		try {
		//HomePage
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//LoginPage
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(username);
		lp.setPass(password);
		lp.Loginclick();
		
		//MyAccount
		
		MyAccountPage mcp=new MyAccountPage(driver);
		boolean targetPage=mcp.isMyAccountPageExists();
		
		if(res.equalsIgnoreCase("Valid")) {
			if(targetPage==true) {
				mcp.clickLogOut();
				Assert.assertTrue(true);
				
			}
			
			else {
				Assert.assertTrue(false);
			}
			
			}
		
		if(res.equalsIgnoreCase("Invalid")) {
			if(targetPage==true) {
				mcp.clickLogOut();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
		}
		catch(Exception e) {
			Assert.fail();
		}
		
		logger.info("******Finished**************");
		}
		
		
	}

