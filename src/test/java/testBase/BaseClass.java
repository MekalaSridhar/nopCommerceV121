package testBase;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import org.apache.logging.log4j.LogManager;//log4j
import org.apache.logging.log4j.Logger;   

public class BaseClass {
	
	public Logger logger;
	public Properties p;
	public WebDriver driver;
	
	
	@Parameters({"os","browser"})
	@BeforeClass
	public void setUp(String os,String name) throws InterruptedException, IOException
	{
		
		//loading properties file
		 FileReader file=new FileReader(".//src//test//resources//config.properties");
		 p=new Properties();
		 p.load(file);
		
		//loading log4j file
		logger=LogManager.getLogger(this.getClass());//Log4j
		
		switch(name.toLowerCase())
		{
		case "chrome": driver=new ChromeDriver();break;
		case "safari" : driver = new SafariDriver();break;
		case "firefox": driver=new FirefoxDriver();break;
		default: System.out.println("invalis browser");return;
		}
		
		driver.get(p.getProperty("appURL"));
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	
	@AfterClass
	public void close()
	{
		driver.quit();
	}
	
	
	public String randomString() 
	{
		RandomStringUtils rd=new RandomStringUtils();
		String name=rd.randomAlphabetic(5);
		return name;
	}
	
	public String randomNumber()
	{
		RandomStringUtils rd=new RandomStringUtils();
		String number=rd.randomNumeric(10);
		return number;
	}
	
	public String password()
	{
		RandomStringUtils rd=new RandomStringUtils();
		String name_number=rd.randomAlphabetic(5)+"@"+rd.randomNumeric(5);
		return name_number;
	}
	
	public String email_format()
	{
		RandomStringUtils rd=new RandomStringUtils();
		String email=rd.randomAlphabetic(8)+"@gmail.com";
		return email;
	}
	
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;

	}


}
