package test.java.tests.mobile;

import io.appium.java_client.AppiumDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.mobile.MainPage;
import pages.mobile.SearchPage;
import pages.mobile.ArticlePage;
import utils.AppiumDriverFactory;

public class WikipediaMobileTests {
    
    private AppiumDriver driver;
    private MainPage mainPage;
    private SearchPage searchPage;
    private ArticlePage articlePage;
    
    @BeforeClass
    public void setUp() throws Exception {
        driver = AppiumDriverFactory.createDriver();
        mainPage = new MainPage(driver);
        searchPage = new SearchPage(driver);
        articlePage = new ArticlePage(driver);
    }
    
    @Test(priority = 1, description = "Проверка загрузки главного экрана")
    public void testMainScreenLoadsSuccessfully() {
        Assert.assertTrue(mainPage.isExploreHeaderDisplayed(), 
            "Explore header should be displayed on main screen");
    }
    
    @Test(priority = 2, description = "Поиск статьи и проверка результатов")
    public void testSearchArticle() {
        mainPage.clickSearchButton();
        searchPage.searchFor("Appium");
        
        // Ждем появления результатов
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        Assert.assertTrue(searchPage.areResultsDisplayed(), 
            "Search results should be displayed");
        Assert.assertTrue(searchPage.getNumberOfResults() > 0, 
            "Should have at least one search result");
    }
    
    @Test(priority = 3, description = "Открытие статьи и проверка заголовка")
    public void testOpenArticleAndVerifyTitle() {
        mainPage.clickSearchButton();
        searchPage.searchFor("Selenium");
        
        // Ждем появления результатов
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        String expectedTitle = searchPage.getFirstResultTitle();
        searchPage.clickFirstResult();
        
        String actualTitle = articlePage.getArticleTitle();
        Assert.assertNotNull(actualTitle, "Article title should not be null");
        Assert.assertFalse(actualTitle.isEmpty(), "Article title should not be empty");
        
        // Проверяем, что заголовок статьи соответствует выбранному результату
        Assert.assertTrue(actualTitle.contains("Selenium") || 
                         expectedTitle.contains(actualTitle),
            "Article title should match or contain search term");
    }
    
    @Test(priority = 4, description = "Прокрутка статьи")
    public void testScrollArticle() {
        mainPage.clickSearchButton();
        searchPage.searchFor("Java");
        
        // Ждем появления результатов
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        searchPage.clickFirstResult();
        
        // Проверяем, что контент статьи отображается
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), 
            "Article content should be displayed");
        
        // Выполняем прокрутку
        articlePage.scrollDown();
        
        // Ждем немного после прокрутки
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Проверяем, что мы все еще на странице статьи
        Assert.assertTrue(articlePage.isArticleContentDisplayed(), 
            "Should still be on article page after scrolling");
    }
    
    @Test(priority = 5, description = "Навигация назад к главному экрану")
    public void testBackNavigation() {
        mainPage.clickSearchButton();
        searchPage.searchFor("Android");
        
        // Ждем появления результатов
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        searchPage.clickFirstResult();
        
        // Возвращаемся назад
        articlePage.clickBackButton();
        
        // Проверяем, что вернулись на главный экран
        Assert.assertTrue(mainPage.isExploreHeaderDisplayed(), 
            "Should return to main screen after back navigation");
    }
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}