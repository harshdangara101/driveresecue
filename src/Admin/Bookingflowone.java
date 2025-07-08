package Admin;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Bookingflowone {

	
	@Test
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
        driver.get("https://driverescue-website-qa.vercel.app/en");
        
        Thread.sleep(5000);
        
        loginclass login= new loginclass();
     
        login.login(driver);
       
        
        Thread.sleep(5000);
		
        
        
		
	}

}
