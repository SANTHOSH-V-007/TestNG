package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class AutomationTestingDemo {
  @Test
  public void Login() {
	  WebDriver Demo = new ChromeDriver();
	  Demo.get("https://www.tutorialspoint.com/selenium/practice/login.php");
	  Demo.manage().window().maximize();
	  System.out.println(Demo.getTitle()); 
	  
	  WebElement user = Demo.findElement(By.id("email"));
	  user.sendKeys("santhosh.v@changepond.com");
	  
	  WebElement password = Demo.findElement(By.id("password"));
	  password.sendKeys("Santhosh@123");
	  
	  WebElement button = Demo.findElement(By.xpath("//input[@value='Login']"));
	  button.click();
	  System.out.println(Demo.getTitle());
  }
//  @BeforeMethod
//  public void beforeMethod() {
//  }
//
//  @AfterMethod
//  public void afterMethod() {
//  }
//
//  @BeforeClass
//  public void beforeClass() {
//  }
//
//  @AfterClass
//  public void afterClass() {
//  }
//
//  @BeforeTest
//  public void beforeTest() {
//  }
//
//  @AfterTest
//  public void afterTest() {
//  }
//
//  @BeforeSuite
//  public void beforeSuite() {
//  }
//
//  @AfterSuite
//  public void afterSuite() {
//  }
//
}
