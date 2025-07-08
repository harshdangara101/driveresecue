package Admin;

import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddVehicle {

	
	public  void addv(WebDriver driver) 
	
	{
		
		try 
		{

	      driver.findElement(By.xpath("//img[contains(@alt,'loginedUser')]")).click();
	      
	      driver.findElement(By.xpath("//a[contains(.,'Manage Vehicle')]")).click();
	      Thread.sleep(2000);
	      driver.findElement(By.xpath("//span[@class='flex'][contains(.,'Add New Vehicle')]")).click();
	      Thread.sleep(8000);
	      driver.findElement(By.xpath("//input[@name='vin']")).click();
	      driver.findElement(By.xpath("//input[@name='vin']")).sendKeys(generateRandomVINStyleString(17));     
	      Thread.sleep(2000);
	      System.out.println("VIN Generated");
	      driver.findElement(By.xpath("//input[@name='vehicleName']")).sendKeys("BMW");
	      driver.findElement(By.xpath("//input[@name='model']")).sendKeys("ZAQ");
	      driver.findElement(By.xpath("//select[@name='vehicleType']")).click();
	      Thread.sleep(2000);
	      driver.findElement(By.xpath("//select[@name='vehicleType']/option[8]")).click();
	      driver.findElement(By.xpath("//input[@name=\"color\"]")).sendKeys("Black");
	      driver.findElement(By.xpath("//select[@name='year']")).click();
	      Thread.sleep(2000);
	      driver.findElement(By.xpath("//select[@name=\"year\"]/option[4]")).click();
	      driver.findElement(By.xpath("//textarea[@name=\"specificNote\"]")).sendKeys("Please be take care my luxury vehcile");
	      driver.findElement(By.xpath("//button[@type='submit']")).click();
		}
		catch(Exception e) {
        	// catch login exception
        	System.out.print("login exception->"+e.getMessage());
		
		}
	}

	
	 public static String generateRandomVINStyleString(int length) {
	        String allowedChars = "ABCDEFGHJKLMNPRSTUVWXYZ0123456789";
	        StringBuilder result = new StringBuilder();
	        Random random = new Random();

	        for (int i = 0; i < length; i++) {
	            int index = random.nextInt(allowedChars.length());
	            result.append(allowedChars.charAt(index));
	        }
	     return result.toString();
	
      }
}