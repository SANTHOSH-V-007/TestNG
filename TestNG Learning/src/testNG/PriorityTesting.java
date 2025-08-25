package testNG;

import org.testng.SkipException;
import org.testng.annotations.Test;

public class PriorityTesting {
	
  @Test(priority = 0)
  public void f0() {
	  throw new SkipException("Not yet completed");
	  //System.out.println("zero");
  }
  
  @Test(priority = 1)
  public void f1() {
	  System.out.println("one");
  }
  
  @Test(priority = 2)
  public void f2() {
	  System.out.println("Two");
  }
  
  @Test(priority = 4)
  public void f3() {
	  System.out.println("Three");
  }
  
  @Test(priority = 3)
  public void f4() {
	  System.out.println("four");
  }
  
  @Test(priority = 5)
  public void f5() {
	  System.out.println("Five");
  }
  
  @Test(enabled = false)
  public void f6() {
	  System.out.println("Six");
  }
  
  @Test(priority = -5)
  public void f7() {
	  System.out.println("Seven");
  }
  
  @Test(priority = -3)
  public void f8() {
	  System.out.println("Eigth");
  }
  
  @Test(priority = 'A')
  public void f9() {
	  System.out.println("Nine");
  }
  
}
