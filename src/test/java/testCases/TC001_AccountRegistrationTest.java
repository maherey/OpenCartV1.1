package testCases;


import org.testng.Assert;

import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;


public class TC001_AccountRegistrationTest extends BaseClass{

	
	
	@Test(groups={"Regression","Master"})
	void verify_account_registration() {
		
		logger.info("****** Starting TC001_AccountRegistrationTest*******");
		try {
		
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickRegister();
		
		logger.info("Clicked on Registration Link");
		
		String randomalphanum=randomeAlphaNumeric();
		
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		regpage.setFirstName(randomeString().toUpperCase());
		regpage.setLastName(randomeString().toUpperCase());
		regpage.setEmail(randomeString()+"@gmail.com");// randomly generate string:
		regpage.setTelephone(randomeNumber());
		regpage.setPassword(randomalphanum);
		regpage.setConfirmPassword(randomalphanum);
		regpage.setPolicy();
		regpage.setContinue();
		
		
		logger.info("Validating expected Message");
		String cnfmsg=regpage.getConfirmationmsg();
		
		Assert.assertEquals(cnfmsg,"Your Account Has Been Created!");
		}
		catch(Exception e) {
			logger.error("Test failed");
			logger.debug("Debug Logs");
			Assert.fail();
		}
		logger.info("Test Case completed");
	}
	

	
	
		
}
