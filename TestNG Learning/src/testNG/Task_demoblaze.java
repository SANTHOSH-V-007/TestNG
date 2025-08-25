package testNG;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.google.common.io.Files;

public class Task_demoblaze {
  @Test
  public void demoblaze() throws IOException {
	  
	  WebDriver driver = new ChromeDriver();
	  driver.get("https://demoblaze.com/");
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  
	  WebElement login = driver.findElement(By.id("signin2"));
	  login.click();
	  
	  WebElement username = driver.findElement(By.id("sign-username"));
	  username.sendKeys("Santhosh");
	  
	  WebElement password = driver.findElement(By.id("sign-password"));
	  password.sendKeys("Santhosh@123");
	  
	  WebElement login1 = driver.findElement(By.xpath("//button[@type='button']"));
	  login1.click();
  }
}
