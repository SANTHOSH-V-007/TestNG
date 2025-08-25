package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class Task_forPriority {
	
	WebDriver Demo;
	
  @Test(priority = 1)
  public void Valid() {
	  
	  WebElement user = Demo.findElement(By.id("email"));
	  user.sendKeys("santhosh.v@changepond.com");
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	  WebElement password = Demo.findElement(By.id("password"));
	  password.sendKeys("Santhosh@123");
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	  WebElement button = Demo.findElement(By.xpath("//input[@value='Login']"));
	  button.click();
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  Demo.navigate().back();
	  
  }

  
  @Test(priority = 2)
  public void InValid() {

	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  WebElement user = Demo.findElement(By.id("email"));
	  user.sendKeys("12334");
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	  WebElement password = Demo.findElement(By.id("password"));
	  password.sendKeys("Santhosh@123");
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	  WebElement button = Demo.findElement(By.xpath("//input[@value='Login']"));
	  button.click();
	  
  }
  @BeforeTest
  public void browserSetUpInValid() {
	  Demo= new ChromeDriver();
	  Demo.get("https://www.tutorialspoint.com/selenium/practice/login.php");
	  Demo.manage().window().maximize();
	  
  }

  @AfterTest
  public void tearDownInValid() {
	  Demo.close();
  }
}
