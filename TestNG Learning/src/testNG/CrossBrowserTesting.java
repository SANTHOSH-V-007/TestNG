package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;

public class CrossBrowserTesting {
	
	WebDriver driver;
  @Test
  @Parameters({"browser", "Username", "Password"})
  
  public void browserTesting(String browser,String Username, String Password) throws Exception {
	  if(browser.equalsIgnoreCase("Chrome")) {
		  driver = new ChromeDriver();
		  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  
		  WebElement username = driver.findElement(By.name("username"));
		  username.sendKeys(Username);
		  
		  WebElement password = driver.findElement(By.name("password"));
		  password.sendKeys(Password);
		  
		  WebElement login = driver.findElement(By.xpath("//button[@type='submit']"));
		  login.click();
	  }
	  else if (browser.equalsIgnoreCase("Firefox")){
		  driver = new FirefoxDriver();
		  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  
		  WebElement username = driver.findElement(By.name("username"));
		  username.sendKeys(Username);
		  
		  WebElement password = driver.findElement(By.name("password"));
		  password.sendKeys(Password);
		  
		  WebElement login = driver.findElement(By.xpath("//button[@type='submit']"));
		  login.click();
	  }
	  else if(browser.equalsIgnoreCase("edge")) {
		  driver = new EdgeDriver();
		  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  
		  WebElement username = driver.findElement(By.name("username"));
		  username.sendKeys(Username);
		  
		  WebElement password = driver.findElement(By.name("password"));
		  password.sendKeys(Password);
		  
		  WebElement login = driver.findElement(By.xpath("//button[@type='submit']"));
		  login.click();
	  }
	  else {
		  throw new Exception("Browser not found");
	  }
	  
	  
  }
  @BeforeTest
  public void beforeTest() {
  }

  @AfterTest
  public void afterTest() {
  }

}
