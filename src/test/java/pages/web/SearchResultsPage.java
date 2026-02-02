package test.java.pages.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class SearchResultsPage extends BasePage {
    
    @FindBy(id = "firstHeading")
    private WebElement pageTitle;
    
    @FindBy(xpath = "//div[@class='searchresults']")
    private WebElement searchResults;
    
    @FindBy(xpath = "//div[contains(@class,'search-result')]//a")
    private List<WebElement> resultLinks;
    
    @FindBy(id = "searchSuggestions")
    private WebElement searchSuggestions;
    
    @FindBy(xpath = "//div[@class='suggestion-text']")
    private List<WebElement> suggestionItems;
    
    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }
    
    public String getPageTitle() {
        return pageTitle.getText();
    }
    
    public boolean areResultsDisplayed() {
        return isElementDisplayed(searchResults);
    }
    
    public int getNumberOfResults() {
        return resultLinks.size();
    }
    
    public void clickFirstResult() {
        if (!resultLinks.isEmpty()) {
            click(resultLinks.get(0));
        }
    }
    
    public boolean areSuggestionsDisplayed() {
        return isElementDisplayed(searchSuggestions);
    }
    
    public int getNumberOfSuggestions() {
        return suggestionItems.size();
    }
}