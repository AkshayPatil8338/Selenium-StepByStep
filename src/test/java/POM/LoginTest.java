////package POM;
////
////import org.openqa.selenium.WebDriver;
////import org.openqa.selenium.chrome.ChromeDriver;
////
////import io.github.bonigarcia.wdm.WebDriverManager;
////
////public class LoginTest {
////
////	public static void main(String[] args) {
////		
////		WebDriverManager.chromedriver().setup();
////		WebDriver driver = new ChromeDriver();
////		
////		LoginPage LoginPg = new LoginPage(driver);
////		
////		driver.get("https://www.saucedemo.com/");
////		LoginPg.enterUsername("standard_user");
////		LoginPg.enterPassword("secret_sauce");
////		LoginPg.clickOnLoginBtn();
////
////	}
////
////}
//
//package POM;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//
//public class LoginTest {
//
//    WebDriver driver;
//    LoginPage loginPage;
//
//    @BeforeClass
//    public void setup() {
//        
//        WebDriverManager.chromedriver().setup();
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//
//        loginPage = new LoginPage(driver);
//        driver.get("https://www.saucedemo.com/");
//    }
//
//    @Test
//    public void testLogin() {
//        loginPage.enterUsername("standard_user");
//        loginPage.enterPassword("secret_sauce");
//        loginPage.clickOnLoginBtn();
//    }
//
//    @AfterClass
//    public void teardown() {
//        if(driver != null) {
//            driver.quit();
//        }
//    }
//}
//
