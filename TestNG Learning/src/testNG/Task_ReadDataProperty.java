package testNG;


import java.io.FileReader;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Task_ReadDataProperty {
  @Test
  public void f() throws Exception {
	  
	  FileReader fr = new FileReader("C:\\TestNG Learning\\src\\testNG\\data.Properties");
	  Properties p = new Properties();
	  p.load(fr);
	  WebDriver d = new ChromeDriver();
	  d.get(p.getProperty("ess"));
	  WebElement user= d.findElement(By.id("empid"));
	  user.click();
	  user.sendKeys(p.getProperty("username"));
	  d.findElement(By.name("password")).sendKeys(p.getProperty("pass"));
	  WebElement login=d.findElement(By.xpath("//button[@type='submit']"));
	  login.click();
  }
}
