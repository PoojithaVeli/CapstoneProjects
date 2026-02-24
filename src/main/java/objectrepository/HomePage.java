package objectrepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By getWordPress = By.linkText("Get WordPress");
    By community = By.linkText("Community");
    By photoDirectory = By.linkText("Photo Directory");

    public String getTitle() {
        return driver.getTitle();
    }

    public void clickGetWordPress() {
        driver.findElement(getWordPress).click();
    }

    public void clickPhotoDirectory() {
        driver.findElement(community).click();
        driver.findElement(photoDirectory).click();
    }
}