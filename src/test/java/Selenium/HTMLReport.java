package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.Reporter;

public class HTMLReport {
	
	@Test
	public void testmethod1() {
		
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        
        Reporter.log("Chrome browser opened....");
        driver.get("https://www.google.com/");
        
        Reporter.log("Google url opened....");
        WebElement searchbox = driver.findElement(By.name("q"));
        
        searchbox.sendKeys("india gate");
        Reporter.log("India gate keyword entered....");
        
        searchbox.sendKeys(Keys.ENTER);
        Reporter.log("Enter key pressed....");
        
//        @Test
//        public void testmethod1() {
//        	System.out.println("This is test method1.....");
//        }
//        
//        @Test
//        public void testmethod2() {
//        	System.out.println("This is test method2.....");
//        }
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        

}}
