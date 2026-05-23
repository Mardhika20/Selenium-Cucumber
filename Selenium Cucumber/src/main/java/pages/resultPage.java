package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class resultPage {

    WebDriver driver;

    public resultPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    By errorMessage = By.xpath("//*[@data-test='error']");

    public boolean errorDisplayed() {
        return driver.findElement(errorMessage).isDisplayed();
    }
}