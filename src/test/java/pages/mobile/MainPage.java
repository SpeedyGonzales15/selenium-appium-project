package test.java.pages.mobile;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

public class MainPage extends BasePage {
    
    @AndroidFindBy(id = "org.wikipedia:id/fragment_feed_header")
    @iOSXCUITFindBy(accessibility = "Explore")
    private WebElement exploreHeader;
    
    @AndroidFindBy(accessibility = "Search Wikipedia")
    @iOSXCUITFindBy(accessibility = "Search Wikipedia")
    private WebElement searchButton;
    
    @AndroidFindBy(id = "org.wikipedia:id/nav_tab_reading_lists")
    @iOSXCUITFindBy(accessibility = "Saved")
    private WebElement savedTab;
    
    @AndroidFindBy(id = "org.wikipedia:id/nav_tab_news")
    @iOSXCUITFindBy(accessibility = "Edits")
    private WebElement editsTab;
    
    @AndroidFindBy(id = "org.wikipedia:id/nav_tab_explore")
    @iOSXCUITFindBy(accessibility = "Explore")
    private WebElement exploreTab;
    
    @AndroidFindBy(id = "org.wikipedia:id/view_card_header_title")
    @iOSXCUITFindBy(accessibility = "Featured article")
    private WebElement featuredArticleTitle;
    
    public MainPage(AppiumDriver driver) {
        super(driver);
    }
    
    public boolean isExploreHeaderDisplayed() {
        return isElementDisplayed(exploreHeader);
    }
    
    public void clickSearchButton() {
        click(searchButton);
    }
    
    public void clickSavedTab() {
        click(savedTab);
    }
    
    public void clickEditsTab() {
        click(editsTab);
    }
    
    public void clickExploreTab() {
        click(exploreTab);
    }
    
    public String getFeaturedArticleTitle() {
        return featuredArticleTitle.getText();
    }
}