package test.java.pages.mobile;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

public class ArticlePage extends BasePage {
    
    @AndroidFindBy(id = "org.wikipedia:id/view_page_title_text")
    @iOSXCUITFindBy(accessibility = "Article title")
    private WebElement articleTitle;
    
    @AndroidFindBy(id = "org.wikipedia:id/view_page_subtitle_text")
    @iOSXCUITFindBy(accessibility = "Article subtitle")
    private WebElement articleSubtitle;
    
    @AndroidFindBy(accessibility = "Add this article to a reading list")
    @iOSXCUITFindBy(accessibility = "Save")
    private WebElement saveButton;
    
    @AndroidFindBy(accessibility = "Table of contents")
    @iOSXCUITFindBy(accessibility = "Table of contents")
    private WebElement tableOfContents;
    
    @AndroidFindBy(id = "org.wikipedia:id/page_web_view")
    @iOSXCUITFindBy(className = "XCUIElementTypeWebView")
    private WebElement articleContent;
    
    @AndroidFindBy(accessibility = "Navigate up")
    @iOSXCUITFindBy(accessibility = "Back")
    private WebElement backButton;
    
    public ArticlePage(AppiumDriver driver) {
        super(driver);
    }
    
    public String getArticleTitle() {
        return articleTitle.getText();
    }
    
    public String getArticleSubtitle() {
        return articleSubtitle.getText();
    }
    
    public void clickSaveButton() {
        click(saveButton);
    }
    
    public void clickTableOfContents() {
        click(tableOfContents);
    }
    
    public boolean isArticleContentDisplayed() {
        return isElementDisplayed(articleContent);
    }
    
    public void clickBackButton() {
        click(backButton);
    }
    
    public void scrollDown() {
        // Простая реализация скролла вниз
        driver.executeScript("mobile: scroll", 
            "{\"direction\": \"down\"}");
    }
}