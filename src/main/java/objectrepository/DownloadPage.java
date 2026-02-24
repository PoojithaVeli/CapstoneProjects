package objectrepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DownloadPage {

    WebDriver driver;

    public DownloadPage(WebDriver driver) {
        this.driver = driver;
    }

    By middleText = By.xpath("//h1");

    public String verifyText() {
        return driver.findElement(middleText).getText();
    }
}