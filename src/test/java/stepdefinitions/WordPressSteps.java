package stepdefinitions;

import org.testng.Assert;
import base.BaseClass;
import objectrepository.HomePage;
import objectrepository.DownloadPage;
import objectrepository.CommunityPage;
import io.cucumber.java.en.*;

public class WordPressSteps extends BaseClass {

    HomePage home;
    DownloadPage download;
    CommunityPage community;

    @Given("User launches WordPress website")
    public void launch() {
        setup();
        home = new HomePage(driver);
    }

    @Then("Verify the title of the page")
    public void verifyTitle() {
        Assert.assertTrue(home.getTitle().contains("WordPress"));
    }

    @When("User clicks on Get WordPress")
    public void clickGetWordPress() {
        home.clickGetWordPress();
        download = new DownloadPage(driver);
    }

    @Then("Verify middle text")
    public void verifyMiddleText() {
        Assert.assertEquals(download.verifyText(), "Get WordPress");
    }

    @When("User clicks on Photo Directory")
    public void clickPhoto() {
        home.clickPhotoDirectory();
        community = new CommunityPage(driver);
    }

    @And("User searches for picture {string}")
    public void searchPic(String name) {
        community.searchPicture(name);
    }

    @Then("Verify pictures are displayed")
    public void verifyImages() {
        Assert.assertTrue(community.getImageCount() > 0);
        tearDown();
    }
}