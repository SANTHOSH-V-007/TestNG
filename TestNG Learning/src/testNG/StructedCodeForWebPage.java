package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class StructedCodeForWebPage {
	
	 WebDriver Demo;
	 
  @Test
  public void loginCredentials() {
	  
	  WebElement user = Demo.findElement(By.id("email"));
	  user.sendKeys("santhosh.v@changepond.com");
	  
	  WebElement password = Demo.findElement(By.id("password"));
	  password.sendKeys("Santhosh@123");
	  
	  WebElement button = Demo.findElement(By.xpath("//input[@value='Login']"));
	  button.click();
  }
  
  @BeforeTest
  public void browserSetUp() {
	  Demo= new ChromeDriver();
	  Demo.get("https://www.tutorialspoint.com/selenium/practice/login.php");
	  Demo.manage().window().maximize();
  }
  
  @AfterTest
  public void tearDown() {
	  Demo.close();
  }

}
