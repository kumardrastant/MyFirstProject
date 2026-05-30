package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;



public class MyFirstTestCases {
	WebDriver driver;
@BeforeMethod
public void beforeMethod() {
	 driver=new ChromeDriver();
	driver.get("https://www.zoho.com/all-products.html?");
}
@Test
public void Test1() throws InterruptedException {
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	driver.findElement(By.xpath("//a[@class='zgh-login' and text()='Sign In']")).click();
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	WebElement element=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("#login_id")));
	element.sendKeys("kumardrastant@gmail.com");
	driver.findElement(By.xpath("//button[@class='btn blue' and @id='totpverifybtn']")).click();
	driver.findElement(By.xpath("//input[@placeholder='Enter password']")).sendKeys("Is4secg@ibm");
	driver.findElement(By.xpath("//button[@id='nextbtn']")).click();
	
}
}
