package Admin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginclass {

	public void login(WebDriver driver)  {
		
//		 driver.get("https://driverescue-website-qa.vercel.app/en");
	        
//	        Thread.sleep(5000);
	        
		  try
	        {
	      driver.findElement(By.xpath("//button[contains(.,'Login or Signup')]")).click();
	      driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("25802580");
	      driver.findElement(By.xpath("//span[@id='headlessui-checkbox-:r7:']//*[name()='svg']")).click();
	      driver.findElement(By.xpath("//span[normalize-space()='Continue']")).click();
	      Thread.sleep(4000);
	      driver.findElement(By.xpath("//input[contains(@aria-label,'Please enter OTP character 1')]")).sendKeys("1");
	      Thread.sleep(2000);
	      driver.findElement(By.xpath("//input[contains(@aria-label,'Please enter OTP character 2')]")).sendKeys("2");
	      Thread.sleep(2000);
	      driver.findElement(By.xpath("//input[contains(@aria-label,'Please enter OTP character 3')]")).sendKeys("3");
	      Thread.sleep(2000);
	      driver.findElement(By.xpath("//input[contains(@aria-label,'Please enter OTP character 4')]")).sendKeys("4");
	      Thread.sleep(5000);
	      driver.findElement(By.xpath("//span[@class='flex'][contains(.,'Login')]")).click();
	        }
	        catch(Exception e) {
	        	// catch login exception
	        	System.out.print("login exception->"+e.getMessage());
	        }
		

	}

	

}
