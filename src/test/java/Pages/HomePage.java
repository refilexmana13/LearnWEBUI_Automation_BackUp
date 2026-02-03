package Pages;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// adalah page setelah login memvalidasi apa saja yang ada di dalam homepage
public class HomePage {
    //data
    WebDriver driver;

    //attribut yang akan divalidasi
    By tshirtItem = By.xpath("//*[@id=\"item_1_title_link\"]/div");

    //constructor method
    public HomePage (WebDriver driver){
        this.driver = driver;
    }

    //method untuk memvalidasi
    public void validateTshirtIsDisplayed(){
        Assertions.assertTrue(driver.findElement(tshirtItem).isDisplayed());
    }
}
