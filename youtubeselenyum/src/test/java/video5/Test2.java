package video5;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Test2 {
    WebDriver driver;
   @Before
    public void setup(){
       WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

    }
    @Test
    public void test1(){

        driver.get("https://www.google.com");  //automationexcercise sayfası acse yapıyor



    }
    @Test
    public void test2(){

        driver.get("https://www.youtube.com");



    }
    @After
    public void tearDown(){
       driver.close();
    }
}
