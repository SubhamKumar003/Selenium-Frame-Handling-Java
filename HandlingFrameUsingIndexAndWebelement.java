package HandlingFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFrameUsingIndexAndWebelement {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		Thread.sleep(4000);
		
		//Switch the driver control to the frame..ee
		driver.switchTo().frame(0);
		Thread.sleep(3000);
		
		//Identify UN text field...
		driver.findElement(By.id("username")).sendKeys("subham");
		Thread.sleep(3000);
		
		//Identify PWD text field...
		driver.findElement(By.id("password")).sendKeys("155726376324");
		Thread.sleep(3000);
		
		//Click on login
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(3000);
		
		//Switch back driver control to the main webpage
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		
		//print senarios text
		WebElement reviews= driver.findElement(By.xpath("//p[text()='Scenarios']"));
		System.out.println(reviews.getText());
		
		
		driver.quit();
	}

}
