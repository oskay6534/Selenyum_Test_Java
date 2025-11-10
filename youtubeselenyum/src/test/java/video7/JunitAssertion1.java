package video7;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class JunitAssertion1 {
    @Test
    public void test1(){
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
       // sayfaya gitiğini test et
        driver.get("https://automationexercise.com/");
        WebElement logoElementi=driver.findElement(By.xpath("//img[@src=\"/static/images/home/logo.png\"]"));
        Assert.assertTrue(logoElementi.isDisplayed());
        //sayfadkai sign upa bas
        WebElement signUpLinki=driver.findElement(By.xpath("//a[text()=\" Signup / Login\"]"));
         signUpLinki.click();
         // signuptan sonra  loign to your accont yazısı varmı
         WebElement loginYazisi=driver.findElement(By.xpath("//h2[text()=\"Login to your account\"]"));
         Assert.assertTrue(loginYazisi.isDisplayed());
         // Enter correct email and password
        WebElement emailAdresKutusu=driver.findElement(By.xpath("//input[@data-qa=\"login-email\"]"));
        emailAdresKutusu.sendKeys("ahmet@nehaber.com");
        WebElement emailSifre=driver.findElement(By.xpath("//input[@data-qa=\"login-password\"]"));
        emailSifre.sendKeys("12345");
        driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
         WebElement yazi=driver.findElement(By.xpath("//p[text()=\"Your email or password is incorrect!\"]"));
         Assert.assertTrue(yazi.isDisplayed());
        System.out.println(yazi.getText());
    }
}
