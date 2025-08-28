package guru_reg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class Guru_reg {

	public static void main(String[] args) {
		System.setProperty("webdriver.gecko.driver","C:\\Users\\user\\Downloads\\geckodriver-v0.26.0-win64\\geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		driver.findElement(By.cssSelector("input[name='firstName']")).sendKeys("deepthi");
		
		driver.findElement(By.cssSelector("input[name=\"lastName\"]")).sendKeys("George");
		driver.findElement(By.cssSelector("input[name=\"phone\"]")).sendKeys("9947010203");
		driver.findElement(By.cssSelector("input[id=\"userName\"]")).sendKeys("dee@gmail.com");
		driver.findElement(By.cssSelector("input[name=\"address1\"]")).sendKeys("anu house");
	    driver.findElement(By.cssSelector("input[name=\"city\"]")).sendKeys("kannur");
	    driver.findElement(By.cssSelector("input[name=\"state\"]")).sendKeys("kerala");
	    driver.findElement(By.cssSelector("input[name=\"postalCode\"]")).sendKeys("680521");
	    driver.findElement(By.cssSelector("select[name=\"country\"]")).sendKeys("BHUTAN");
	    driver.findElement(By.cssSelector("input[id=\"email\"]")).sendKeys("dee@gmail.com");
	    driver.findElement(By.cssSelector("input[name=\"password\"]")).sendKeys("deepthi");
	    driver.findElement(By.cssSelector("input[name=\"confirmPassword\"]")).sendKeys("deepthi");
	    driver.findElement(By.cssSelector("input[name=\"submit\"]")).click();
	   // driver.findElement(By.xpath("//input[@name='submit']")).click();
	    
	}

}
