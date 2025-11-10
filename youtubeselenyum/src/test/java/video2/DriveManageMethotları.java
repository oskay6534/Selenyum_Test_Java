package video2;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class DriveManageMethotları {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        System.out.println(driver.manage().window().getSize()); // ACILAN PENCERİNİN BOYUTNU ODNURUR
        System.out.println(driver.manage().window().getPosition());// acılan pencerenin pozisoynunu dondurur
        // DRİVER SELENYUM METOTLARI BİZE SOL ALT KOSEYŞ VERŞİR
        //driver.manage().window().setPosition(new Point(15,15));
        //driver.manage().window().setSize(new Dimension(900,600));
        // / ////////

        driver.manage().window().maximize();
        System.out.println(driver.manage().window().getSize()); // ACILAN PENCERİNİN BOYUTNU ODNURUR
        System.out.println(driver.manage().window().getPosition());
        driver.manage().window().fullscreen();
        System.out.println(driver.manage().window().getSize()); // ACILAN PENCERİNİN BOYUTNU ODNURUR
        System.out.println(driver.manage().window().getPosition());
        driver.manage().window().minimize();

        // /////////
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        /*      wait konusunu ilerde tek basina ele alacagiz
                ancak her class icin yapmamiz gereken bir ayar oldugu icin burada kisaca deginelim
                implicitlyWait : driver'a sayfanin yuklenmesi ve kullanacagimiz webelementlerin bulunmasi icin
                                 bekleyecegi maximum sureyi belirtir.
                                 driver bu sure icerisinde sayfa yuklenir/web element bulunursa
                                 beklemeden calismaya devam eder.
                                 bu sure bittigi halde sayfa yuklenememis/webElement bulunamamissa
                                 exception vererek calismayi durdurur

                Duration.ofSeconds(15) : Duration class'i Selenium-4 ile gelen zaman class'idir
                                         Yani driver'a ne kadar bekleyecegini soyler
                                         Duration.ofSeconds(15) yerine milis,minutes,hours da kullanilabilir
         */

        /* NOT :    Driver'in istedigimiz islemleri yaparken sorunla karsilasmamasi icin
                    driver.manage() method'larindan
                    maximize() ve implicitlyWait() method'larinin her test'te kullanilmasi
                    FAYDALI OLACAKTIR

         */

    }
}
