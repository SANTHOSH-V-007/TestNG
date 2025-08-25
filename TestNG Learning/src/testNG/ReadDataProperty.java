package testNG;


import java.io.FileReader;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ReadDataProperty {
  @Test
  public void f() throws Exception {
	  FileReader fr = new FileReader("C:\\TestNG Learning\\src\\testNG\\data.Properties");
	  Properties p = new Properties();
	  p.load(fr);
	  WebDriver d = new ChromeDriver();
	  d.get(p.getProperty("url"));
	  Thread.sleep(1000);
	  d.findElement(By.name("q")).sendKeys(p.getProperty("un"));
	  d.findElement(By.name("btnk")).submit();
  }
}
