package project_selenium;



import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Openbrowser {

	public static void main(String[] args) {
		
		//1. Launch the Chrome browser.
		
				WebDriver driver=new ChromeDriver();
				
			//2. Maximize the browser window.
				
				driver.manage().window().maximize();
				
			//3. Open the ActiTime application.
				
				driver.get("https://www.google.com");
				
			//4. Verify and print the page title.
				
				@Nullable
				String name = driver.getTitle();
				
				System.out.println("page title is "+name);
				
			//	5. Verify and print the current URL.
				
				driver.navigate().to("https://ticketnew.com/movies/chennai");
				
				String name2 = driver.getTitle();
				
				System.out.println("The new page url is "+name2);
				
				//6. Resize the browser window to 1000 × 700 using the Dimension class.
				
				Dimension s = driver.manage().window().getSize();
				
				System.out.println("the window size  "+s);
				
				Dimension dmen=new Dimension(1000,700);
			
				driver.manage().window().setSize(dmen);
				
				System.out.println("the size of window changed to  "+dmen);
				
				//7. Move the browser window to the position (200, 100) using the Point class.
				
				Point p = driver.manage().window().getPosition();
				
				System.out.println("the window position   "+p);
				 
				//8. Navigate to the Google website.
				
				driver.navigate().to("https://www.google.com");
				
				//9. Verify and print the Google page title.
				
				String name3 = driver.getTitle();
				
				System.out.println("The new page url is "+name3);
				
				//10. Navigate back to the ActiTime application.
				
				driver.navigate().back();
				
				//11. Refresh the current page.
				
				driver.navigate().refresh();
				
				//12. Navigate forward to the Google page.
				
				driver.navigate().forward();
				
				//13. Minimize the browser window.
				
				driver.manage().window().minimize();
				
				//14. Close all browser windows.
				
				driver.close();
	}

}
