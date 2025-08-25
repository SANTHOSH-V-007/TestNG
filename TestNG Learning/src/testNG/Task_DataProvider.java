package testNG;

import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;

public class Task_DataProvider {
  @Test(dataProvider = "dp")
  public void testTrackLogin(String Username, String Password) throws InterruptedException {
	  
	  WebDriver driver = new ChromeDriver();
	  driver.get("https://testtrack.org/login-demo");
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	  WebElement username = driver.findElement(By.id("username"));
	  username.sendKeys(Username);
	  
	  WebElement password = driver.findElement(By.id("password"));
	  password.sendKeys(Password);
	  
	  WebElement login = driver.findElement(By.id("login-submit"));
	  login.click();
	  Thread.sleep(2000);
	  driver.close();
	  
  }
  
  @Test(dataProvider = "cp")
  public void testTrackLogin1(String Username, String Password) throws InterruptedException {
	  
	  WebDriver driver = new ChromeDriver();
	  driver.get("https://testtrack.org/login-demo");
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	  WebElement username = driver.findElement(By.id("username"));
	  username.sendKeys(Username);
	  
	  WebElement password = driver.findElement(By.id("password"));
	  password.sendKeys(Password);
	  
	  WebElement login = driver.findElement(By.id("login-submit"));
	  login.click();
	  Thread.sleep(2000);
	  driver.close();
	  
  }

  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
      new Object[] { "testuser", "password123" },
      new Object[] { "testuser", "password" },
      new Object[] { "test", "password123" },
    }; 
    
  }
  
  @DataProvider
  public Object[][] cp() {
    return new Object[][] {
      new Object[] { "testuser", "password123" },
      new Object[] { "testuser", "password" },
      new Object[] { "test", "password123" },
    };
  }
 }
