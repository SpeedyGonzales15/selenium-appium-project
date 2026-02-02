package test.java.pages.mobile;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SearchPage extends BasePage {
    
    @AndroidFindBy(id = "org.wikipedia:id/search_src_text")
    @iOSXCUITFindBy(accessibility = "Search Wikipedia")
    private WebElement searchInput;
    
    @AndroidFindBy(id = "org.wikipedia:id/page_list_item_title")
    @iOSXCUITFindBy(className = "XCUIElementTypeCell")
    private List<WebElement> searchResults;
    
    @AndroidFindBy(id = "org.wikipedia:id/search_empty_view")
    @iOSXCUITFindBy(accessibility = "No results found")
    private WebElement noResultsView;
    
    @AndroidFindBy(id = "org.wikipedia:id/page_list_item_description")
    private List<WebElement> resultDescriptions;
    
    public SearchPage(AppiumDriver driver) {
        super(driver);
    }
    
    public void searchFor(String query) {
        type(searchInput, query);
    }
    
    public void clickFirstResult() {
        if (!searchResults.isEmpty()) {
            click(searchResults.get(0));
        }
    }
    
    public int getNumberOfResults() {
        return searchResults.size();
    }
    
    public boolean areResultsDisplayed() {
        return !searchResults.isEmpty();
    }
    
    public boolean isNoResultsDisplayed() {
        return isElementDisplayed(noResultsView);
    }
    
    public String getFirstResultTitle() {
        if (!searchResults.isEmpty()) {
            return searchResults.get(0).getText();
        }
        return "";
    }
}