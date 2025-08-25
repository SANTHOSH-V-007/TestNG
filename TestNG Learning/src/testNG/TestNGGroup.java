package testNG;

import org.testng.annotations.Test;

public class TestNGGroup {
	
  @Test(groups ={"smoke"})
  public void a() {
	  System.out.println("I am first");
  }
  @Test(groups = {"sanity"})
  public void b() {
	  System.out.println("I am second");
  }
  @Test(groups ={"smoke"})
  public void c() {
	  System.out.println("I am third");
  }
  @Test(groups = {"sanity"})
  public void d() {
	  System.out.println("I am fourth");
  }
  @Test(groups ={"smoke"})
  public void e() {
	  System.out.println("I am five");
  }
  @Test(groups = {"sanity"})
  public void f() {
	  System.out.println("I am six");
  }
  @Test(groups ={"smoke"})
  public void g() {
	  System.out.println("I am seven");
  }
}
