package POM.TestComponents;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class Base {
	   protected WebDriver driver ;
	
	 @BeforeMethod(alwaysRun=true)
	public void launchBrowser() throws IOException {
		Properties pro = new Properties();
		FileInputStream fis = new FileInputStream(
				"/Users/ashitosh/eclipse-workspace/SeleniumFrameWork/src/main/java/Resources/config.properties");
		pro.load(fis);
		String browserName = pro.getProperty("browser");
		String Url = pro.getProperty("url");
		if (browserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else {
			driver = new EdgeDriver();
		}
		driver.get(Url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	}
	
	 @AfterMethod(alwaysRun=false)
	public void closeBrowser() {
		driver.close();
	}


}
