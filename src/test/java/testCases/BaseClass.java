package testCases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;//Log 4j
import org.apache.logging.log4j.Logger;//Log 4j


public class BaseClass {

public static WebDriver driver;

public Logger logger;
public Properties p;
	
	@BeforeClass(groups= {"Sanity", "Regression", "Master","DataDriven"})
	@Parameters({"os","browser"})
	public  void setup(String os,String br) throws IOException {
		
		
		//Loading config.properties file: 
		
		FileReader file=new FileReader("./src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		
		
		
		
		logger=LogManager.getLogger(this.getClass());
		
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			
			DesiredCapabilities capabilities= new DesiredCapabilities();
			
			//OS
			if(os.equalsIgnoreCase("Windows")) {
			capabilities.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("linux")) {
				capabilities.setPlatform(Platform.LINUX);
			}
			else
			{
				System.out.println("No Matching OS");
				return;
			}
			//browser:
			switch(br.toLowerCase()) {
			case "chrome": capabilities.setBrowserName("chrome");break;
			case "edge": capabilities.setBrowserName("MicrosoftEdge");break;
			case "firefox": capabilities.setBrowserName("firefox");break;
			default: System.out.println("No Matching browser"); return;
			}
			
			driver=new RemoteWebDriver(new URL("http://192.168.31.177:4444/wd/hub"),capabilities);
			
			
		}		
		
		if(p.getProperty("execution_env").equalsIgnoreCase("local")) {
		
		
		switch(br.toLowerCase()) {
		case "chrome" :driver=new ChromeDriver();break;
		case "firefox" : driver=new FirefoxDriver();break;
		case "edge": driver=new EdgeDriver();break;
		default : System.out.println("Invalid browser name...");return;
		}
		}
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appURL"));
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups= {"Sanity", "Regression", "Master","DataDriven"})
	void tearDown() {
		driver.close();
	}
	
	
	public String randomeString() {
		@SuppressWarnings("deprecation")
		String generatedString=RandomStringUtils.randomAlphabetic(5);
		return generatedString;
}
	
	
	public String randomeNumber() {
		@SuppressWarnings("deprecation")
		String generatedString=RandomStringUtils.randomNumeric(10);
		return generatedString;
	}
	
	public String randomeAlphaNumeric() {
		
		@SuppressWarnings("deprecation")
		String generatedString=RandomStringUtils.randomAlphabetic(3);
		@SuppressWarnings("deprecation")
		String generatedNumber=RandomStringUtils.randomNumeric(3);
		
		return (generatedString+"@"+generatedNumber);
		
	}
	
	
	public String captureScreen(String tname) throws IOException{
		
		String timeStamp=new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		
		TakesScreenshot takesScreenshot=(TakesScreenshot) driver;
		File sourceFile=takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots"+ tname +"_" + timeStamp;
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
		return targetFilePath;
	}
	
}
