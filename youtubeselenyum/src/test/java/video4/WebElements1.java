package video4;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class WebElements1 {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        // 1. hepsiburada sayfaısna gidiniz ,
        driver.get("https://www.facebook.com");
        //2.arama çugubuna nutella yaz
        WebElement aramaKutusu= driver.findElement(By.xpath("//input[@name='email']"));//.click();
        //3. nutella ayzdıktan sonra entera bas arama islemi yap
        aramaKutusu.sendKeys("nutella");
        //aramaKutusu.submit();
        //4. bulunan sonuc sayısnı yazdırın
        WebElement sonucYaziElementi=driver.findElement(By.xpath("//h2[@class='_8eso']"));
        System.out.println(sonucYaziElementi.getText());
        driver.close();

    }
}
