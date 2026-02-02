package test.java.pages.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class MainPage extends BasePage {
    
    @FindBy(id = "searchInput")
    private WebElement searchInput;
    
    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;
    
    @FindBy(xpath = "//a[@title='English — English — The Free Encyclopedia']")
    private WebElement englishLanguageLink;
    
    @FindBy(xpath = "//strong[contains(text(),'English')]/ancestor::a")
    private List<WebElement> languageLinks;
    
    @FindBy(xpath = "//div[@class='central-featured']")
    private WebElement featuredSection;
    
    @FindBy(id = "js-lang-lists")
    private WebElement languageListSection;
    
    public MainPage(WebDriver driver) {
        super(driver);
    }
    
    public void open() {
        driver.get("https://www.wikipedia.org");
    }
    
    public void searchFor(String query) {
        type(searchInput, query);
        click(searchButton);
    }
    
    public void switchToEnglish() {
        click(englishLanguageLink);
    }
    
    public void clickLanguageLink(String language) {
        for (WebElement link : languageLinks) {
            if (link.getText().contains(language)) {
                click(link);
                break;
            }
        }
    }
    
    public boolean isFeaturedSectionDisplayed() {
        return isElementDisplayed(featuredSection);
    }
    
    public boolean isLanguageListDisplayed() {
        return isElementDisplayed(languageListSection);
    }
}