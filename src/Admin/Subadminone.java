package Admin;

public class Subadminone extends smokeone {

	public static void main(String[] args) {
		
		
		driver.findElement(By.xpath("//a[contains(.,'Subadmin Manager')]")).click();
        Thread.sleep(2000);
    
        driver.findElement(By.xpath("//button[@title='Add subadmin']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("Terry");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("Test");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("terry13@mailnator.com");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("7014013");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//textarea[@placeholder='Enter Address']")).sendKeys("lsljsfjsdf ljfljf sf fls flf ");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id='all']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
     
        
        //Sub Admin Search//
        
        
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@placeholder='Search by email, name and Mobile number']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@placeholder='Search by email, name and Mobile number']")).sendKeys("terry11@mailnator.com");
        Thread.sleep(2000);
        
        
        //Take screen shot
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        // Save the screenshot to desired location
        FileUtils.copyFile(screenshot, new File("F:\\Harsh\\Harsh Projects and details\\Fasttow\\search1.png"));
        Thread.sleep(2000);
        System.out.println("Screenshot taken successfully.");
        
        
        driver.findElement(By.xpath("//button[@title=\"Reset\"]")).click();
        
		
	}

}
