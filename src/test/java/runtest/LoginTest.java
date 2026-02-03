package runtest;

import Pages.HomePage;
import Pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class LoginTest {

    @Test
    public void loginTest() {
        //inisialisasi WEBDriver manager
        WebDriver driver = WebDriverManager.chromedriver().create();

        // inisialisasi class-class yang akan terlibat dari Page object
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);

        // penggunaan wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //navigasi ke halaman utama
        driver.get("https://www.saucedemo.com/");

        //integrasikan dengan test login
        loginPage.inputUsername("standard_user");
        loginPage.inputPassword("secret_sauce");
        loginPage.clickLoginButton();

        // validasi homepage
        homePage.validateTshirtIsDisplayed();
    }
}
