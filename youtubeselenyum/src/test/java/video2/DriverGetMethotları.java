package video2;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverGetMethotları{
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        //1.
        driver.get("https://www.amazon.com");
        //2.
        System.out.println(driver.getTitle());

        //3.
        System.out.println("url:"+driver.getCurrentUrl());

        //4. driver.getPageSource(): -->içinde bulkundugu syafanaın kyanak kdolarını donruur
        //System.out.println("-----------------------");
      //  System.out.println(driver.getPageSource());
       // System.out.println( "----------------------");
      //5 driver.getWindowHandle()--> içiçnde oldugu sayfanın UNOQUE kodunu kodunu dondurur

    }
}
