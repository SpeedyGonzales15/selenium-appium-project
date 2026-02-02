package test.java.tests.web;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.web.MainPage;
import pages.web.SearchResultsPage;
import utils.ConfigReader;
import utils.WebDriverFactory;

public class WikipediaWebTests {
    
    private WebDriver driver;
    private MainPage mainPage;
    private SearchResultsPage searchResultsPage;
    
    @BeforeClass
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        driver.get(ConfigReader.getBaseUrl());
        mainPage = new MainPage(driver);
        searchResultsPage = new SearchResultsPage(driver);
    }
    
    @Test(priority = 1, description = "Проверка загрузки главной страницы")
    public void testMainPageLoadsSuccessfully() {
        mainPage.open();
        
        Assert.assertTrue(mainPage.isFeaturedSectionDisplayed(), 
            "Featured section should be displayed");
        Assert.assertTrue(mainPage.isLanguageListDisplayed(), 
            "Language list section should be displayed");
    }
    
    @Test(priority = 2, description = "Поиск статьи и проверка результатов")
    public void testSearchFunctionality() {
        mainPage.open();
        mainPage.searchFor("Selenium WebDriver");
        
        Assert.assertTrue(searchResultsPage.areResultsDisplayed(), 
            "Search results should be displayed");
        Assert.assertTrue(searchResultsPage.getNumberOfResults() > 0, 
            "Should have at least one search result");
    }
    
    @Test(priority = 3, description = "Проверка заголовка статьи")
    public void testArticleTitle() {
        mainPage.open();
        mainPage.searchFor("Java programming language");
        searchResultsPage.clickFirstResult();
        
        String title = searchResultsPage.getPageTitle();
        Assert.assertNotNull(title, "Article title should not be null");
        Assert.assertFalse(title.isEmpty(), "Article title should not be empty");
    }
    
    @Test(priority = 4, description = "Переключение языка на английский")
    public void testLanguageSwitching() {
        mainPage.open();
        mainPage.switchToEnglish();
        
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("en.wikipedia.org"), 
            "Should be redirected to English Wikipedia");
    }
    
    @Test(priority = 5, description = "Проверка поисковых подсказок")
    public void testSearchSuggestions() {
        mainPage.open();
        mainPage.searchFor("test");
        
        // Дожидаемся появления подсказок
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        Assert.assertTrue(searchResultsPage.areSuggestionsDisplayed() || 
                         searchResultsPage.getNumberOfSuggestions() > 0,
            "Search suggestions should be displayed");
    }
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}