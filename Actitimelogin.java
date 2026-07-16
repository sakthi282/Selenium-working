package project_selenium;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Actitimelogin {


		public static void main(String[] args) throws InterruptedException {
			// TODO Auto-generated method stub


		
			        // 1. Launch the browser
			
			        WebDriver driver = new ChromeDriver();

			        // Maximize the browser
			        
			        driver.manage().window().maximize();

			        // 2. Open the ActiTime application URL
			        
			        driver.get("https://online.actitime.com/si/login.do");

			        // 3. Verify that the Login page is displayed
			    
			        @Nullable
				     String title = driver.getTitle();
			        
			        System.out.println("the title of the page is "+title);
			        
			        // 4. Enter the Username
			        
			WebElement element = driver.findElement(By.name("username"));
			
			element.sendKeys("sakthi3070@gmail.com");
			
			Thread.sleep(3000);
			
			// 5. Enter the Password;
			
			        driver.findElement(By.name("pwd")).sendKeys("sakthi@001");
			        
			        Thread.sleep(3000);
			        
			        // 6. Click the Login button
			        
			        driver.findElement(By.id("loginButton")).click();

			       			       
			        // 7. Verify that the login operation is successful
			        
			        String title2 = driver.getTitle();

			         System.out.println(" operation login "+title2);
			        

			        // Close the browser
			       // driver.close();

	}

}
