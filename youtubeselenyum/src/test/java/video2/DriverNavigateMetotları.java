package video2;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverNavigateMetotları {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://amazon.com");
        driver.navigate().to("https://google.com"); // sonraki sayfaya geçer
        driver.navigate().back();// bir onceki syafaya gider
        driver.navigate().forward(); // back ile geldiğin syafaya geri gidersin
        driver.navigate().refresh(); // buludngudu sayfayı yenielr
        driver.close(); //  bulndugu chromu kapatır
        driver.quit();//; birden fazla tab veya winodw varsa onalrı kpatır yani bşirden fazla chrpomu
    }
}
