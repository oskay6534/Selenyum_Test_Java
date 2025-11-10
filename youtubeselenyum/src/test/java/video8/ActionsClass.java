package video8;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.time.Duration;

public class ActionsClass {
    @Test
    public void test1() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.get("https://automationexercise.com/");
        driver.findElement(By.xpath("//a[text()=\" Signup / Login\"]")).click();
        Actions action = new Actions(driver);
        WebElement nameKutusu= driver.findElement(By.xpath("//input[@name=\"name\"]"));
        action.click(nameKutusu).sendKeys("mustafa").sendKeys(Keys.TAB).sendKeys("mustafa@hotmail.com").
        sendKeys(Keys.TAB).sendKeys(Keys.ENTER).perform();

        WebElement titleChexkbox=driver.findElement(By.xpath("//input[@id=\"id_gender1\"]"));
        action.click(titleChexkbox).sendKeys(Keys.TAB).sendKeys(Keys.TAB).sendKeys("12345").
          sendKeys(Keys.TAB).sendKeys("15").sendKeys(Keys.TAB).sendKeys("jjj").sendKeys(Keys.TAB).sendKeys("1998").perform();
        driver.close();

    }
}
