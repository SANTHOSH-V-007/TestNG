package testNG;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;

public class Task_parametrized {
	
	WebDriver Demo;
  @Test
  @Parameters({"Fname","Lname","Add","email","phoneNumber","skill","year","months","days"})
  public void LoginDetails(String Fname,String Lname,String Add,String email,String phoneNumber,String skill,String year,String months,String days) {
	  
	  WebElement firstname = Demo.findElement(By.xpath("//input[@placeholder='First Name']"));
	  firstname.sendKeys(Fname);
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
	  
	  WebElement lastname = Demo.findElement(By.xpath("//input[@placeholder='Last Name']"));
	  lastname.sendKeys(Lname);
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
	  
	  WebElement address = Demo.findElement(By.tagName("textarea"));
	  address.sendKeys(Add);
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
	  
	  WebElement Emailaddress = Demo.findElement(By.xpath("//input[@type='email']"));
	  Emailaddress.sendKeys(email);
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
	  
	  WebElement Phone = Demo.findElement(By.xpath("//input[@type='tel']"));
	  Phone.sendKeys(phoneNumber);
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(100)); 
	  
	  Select s = new Select(Demo.findElement(By.id("Skills")));
	  s.selectByVisibleText(skill);
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(100)); 
	  
	  Select s2 = new Select(Demo.findElement(By.id("yearbox")));
	  s2.selectByValue(year);
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(100)); 
	  
	  Select s3 = new Select(Demo.findElement(By.xpath("//select[@placeholder='Month']")));
	  s3.selectByVisibleText(months);
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(100)); 
		
	  Select s4 = new Select(Demo.findElement(By.xpath("//select[@placeholder='Day']")));
	  s4.selectByValue(days);
	  Demo.manage().timeouts().implicitlyWait(Duration.ofSeconds(100)); 
	  
  }
  @BeforeTest
  public void beforeTest() {
	  Demo= new ChromeDriver();
	  Demo.get("https://demo.automationtesting.in/Register.html");
	  Demo.manage().window().maximize();
  }

  @AfterTest
  public void afterTest() {
	  //Demo.close();
  }

}
