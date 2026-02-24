package objectrepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CommunityPage {

    WebDriver driver;

    public CommunityPage(WebDriver driver) {
        this.driver = driver;
    }

    By searchBox = By.id("wp-block-search__input-8");
    By searchButton = By.xpath("//*[@id=\"wp--skip-link--target\"]/div/div[1]/div[1]/div[1]/form/div/button");
    By images = By.xpath("//img");

    public void searchPicture(String name) {
        driver.findElement(searchBox).sendKeys(name);
        driver.findElement(searchButton).click();
    }
    public int getImageCount() {
        return driver.findElements(images).size();
    }
}