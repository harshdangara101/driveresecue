package Admin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class smoketestone {

	public static void main(String[] args) throws InterruptedException {
	
		
		System.setProperty("webdriver.gecko.driver", "F:\\driver\\geckodriver.exe");


		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
        driver.get("https://driverescue-website-qa.vercel.app/en");
        
      Thread.sleep(5000);
        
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
      Thread.sleep(5000);
      

	}

}
