package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class parameterization {
	
	WebDriver Demo;
	
  @Test
  @Parameters({"usermail","userpassword"})
  public void Login(String usermail, String userpassword) {
	  
	  WebElement user = Demo.findElement(By.id("email"));
	  user.sendKeys(usermail);
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	  WebElement password = Demo.findElement(By.id("password"));
	  password.sendKeys(userpassword);
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	  WebElement button = Demo.findElement(By.xpath("//input[@value='Login']"));
	  button.click();
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  Demo.navigate().back();
  }
  @BeforeTest
  public void beforeTest() {
	  
	  Demo= new ChromeDriver();
	  Demo.get("https://www.tutorialspoint.com/selenium/practice/login.php");
	  Demo.manage().window().maximize();
  }

  @AfterTest
  public void afterTest() {
	  Demo.close();
  }

}
