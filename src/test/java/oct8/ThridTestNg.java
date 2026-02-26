package oct8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ThridTestNg {
    static WebDriver driver;
   @BeforeTest
   public static void setup()throws Throwable {
 driver=new ChromeDriver();
 driver.manage().window().maximize();
 driver.manage().deleteAllCookies();
 driver.navigate().to("http://webapp.qedgetech.com/");
 Thread.sleep(2000);
 driver.findElement(By.name("username")).clear();
 driver.findElement(By.xpath("//input[@id='username']")).sendKeys("admin");
 driver.findElement(By.name("password")).clear();
 driver.findElement(By.xpath("//input[@id='password']")).sendKeys("master");
 driver.findElement(By.xpath("//button[@id='btnsubmit']")).click();
 Thread.sleep(2000);
	 Reporter.log("Executing beforetest",true);
   }
   @Test(groups = "webapp")
   public static void stockitem() {
	   driver.findElement(By.xpath("//a[starts-with(text(),'Stock Items ')]")).click();
	   Reporter.log("executing stockitem",true);
   }
   @Test(dependsOnMethods ="stockitem" )
   public static void suppliers() {
	   driver.findElement(By.xpath("(//a[@href='a_supplierslist.php'])[2]")).click();
	   Reporter.log("Executing suppliers",true);
   }
   @Test(dependsOnMethods ="suppliers" )
   public static void purchase() {
	   driver.findElement(By.xpath("(//a[@href='a_purchaseslist.php?cmd=resetall'])[]")).click();
	   Reporter.log("executing purchase",true);
   }
   @Test(dependsOnMethods ="purchase" )
   public static void customers() {
	   driver.findElement(By.xpath("(//a[@href='a_customerslist.php'])[2]")).click();
	   Reporter.log("executing customers",true);
   }
   @AfterTest
public static void teardown() {
	   Reporter.log("executing teardown");
	   driver.quit();
   }
   

}
