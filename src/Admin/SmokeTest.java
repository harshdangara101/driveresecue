package Admin;

import java.util.Date;
import java.util.Random;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxProfile;

import dev.failsafe.internal.util.Assert;

public class SmokeTest {
	

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.gecko.driver", "F:\\driver\\geckodriver.exe");


		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
        driver.get("https://driverescue-website-qa.vercel.app/en");
        
        Thread.sleep(5000);
        
        loginclass login= new loginclass();
     
        login.login(driver);
       
        
        Thread.sleep(5000);
 
      WebElement element = driver.findElement(By.xpath("//div[contains(text(),'You have successfully logged in')]"));
      String text = element.getText();
      System.out.println("Message :" + text);
     
      String actual = driver.findElement(By.xpath("//div[contains(text(),'You have successfully logged in')]")).getText();
      String expected = "You have successfully logged in";

      if (actual.equals(expected)) {
          System.out.println("Strings match");
      } else {
          System.out.println("Mismatch: " + actual);
      }
      
        
      System.out.println("Logged in successfully");
      
      Thread.sleep(5000);
      
      AddVehicle addv = new AddVehicle();
      addv.addv(driver);


    }
  }


