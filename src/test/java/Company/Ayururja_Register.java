package Company;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Ayururja_Register {

	public static void main(String[] args) throws InterruptedException {
		
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://ayururja.com/resistration");
        
        String ID1 = "AU104702";
        
        driver.findElement(By.id("sponcer_id")).sendKeys(ID1);
        Thread.sleep(500);
        driver.findElement(By.id("first_name")).sendKeys("5");
        Thread.sleep(1000);
        driver.findElement(By.id("pan")).sendKeys("z12131");
        driver.findElement(By.id("mobile")).sendKeys("114178521478");
        driver.findElement(By.id("email")).sendKeys("aks11@gmail.com");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("confirm_password")).sendKeys("123456");
        
        WebElement dropdown = driver.findElement(By.xpath("//*[@id=\"position\"]"));
        Select select = new Select(dropdown);
        select.selectByVisibleText("Left");
        //select.selectByVisibleText("Right");
        
        driver.findElement(By.xpath("//*[@id=\"myForm\"]/div[9]/label/input")).click();
        driver.findElement(By.id("registrationSubButton")).click();

	}

}
