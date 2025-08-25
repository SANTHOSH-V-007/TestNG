package testNG;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionDemo {
	WebDriver driver;
  @Test
  public void f() {
	  driver = new ChromeDriver();
	  driver.get("https://www.google.com");
	  SoftAssert sa = new SoftAssert();
	  
	  String exTitle = driver.getTitle();
	  String acTitle = "Googlerr";
	  sa.assertEquals(exTitle, acTitle);
	  System.out.println("Test completed");
	  sa.assertAll();
  }
}
