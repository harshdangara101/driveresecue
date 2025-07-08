package Admin;

import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class validationcheck {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.gecko.driver", "F:\\driver\\geckodriver.exe");


		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
        driver.get("https://driverescue-admin-qa.vercel.app/login");
        
        
        // Log in Flow////
        driver.findElement(By.xpath("//input[@name='email']")).sendKeys("1driverescue@mailinator.com");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("1Octal@123");
        Thread.sleep(15000);
        driver.findElement(By.xpath("//button[contains(.,'Login')]")).click();
        
		//check for the validation message
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement toast1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'ml-3 text-sm font-normal')]"))); 
        String toastText1 = toast1.getText();
        System.out.println("Toast message 1 : "   +  toastText1 );
        
        driver.navigate().refresh();
        Thread.sleep(4000);
        
        driver.findElement(By.xpath("//button[contains(.,'Login')]")).click();
        
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement toast2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[normalize-space()='Please enter email ID.']"))); 
        String toastText2 = toast2.getText();
        System.out.println("Toast message 2 : "   +  toastText2 );
        
        Thread.sleep(5000);
        
        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement toast3 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[normalize-space()='Please enter password.']"))); 
        String toastText3 = toast3.getText();
        System.out.println("Toast message 3 : "   +  toastText3 );
        
        Thread.sleep(5000);
        
        driver.navigate().refresh();
        
        driver.findElement(By.xpath("//input[@name='email']")).sendKeys("1driverescue@mailinator.com");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("1Octal@123");
        driver.findElement(By.xpath("//button[contains(.,'Login')]")).click();
        
        WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement toast4 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(.,'Please enter the CAPTCHA code..')]"))); 
        String toastText4 = toast4.getText();
        System.out.println("Toast message 4 : "   +  toastText4 );
        
        
        
        
        
        
	}
}
