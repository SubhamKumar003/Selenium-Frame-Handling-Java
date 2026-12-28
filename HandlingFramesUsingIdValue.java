package HandlingFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFramesUsingIdValue {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.zomato.com/Restaurents/reviews");
		Thread.sleep(4000);
		
		//Identify login link
		driver.findElement(By.xpath("//a[.='Log in']")).click();
		Thread.sleep(3000);
		
		//Switch the driver control to the frame
		driver.switchTo().frame("auth-login-ui");
		Thread.sleep(3000);
		
		//Identify PhNo text field..
		driver.findElement(By.xpath("//input[@type=\"number\"]")).sendKeys("6287812263");
		Thread.sleep(5000);
		
		//Identify Quit icon..
		driver.findElement(By.xpath("//h2[.='Login']/following-sibling::i")).click();
		Thread.sleep(3000);
		
		//Switch the driver control to the main Webpage..
		driver.switchTo().defaultContent();
		Thread.sleep(4000);
		
		//Identify review button
		WebElement review=driver.findElement(By.xpath("//h1"));
		System.out.println(review.getText());
		Thread.sleep(3000);
		
		driver.quit();

	}
}
