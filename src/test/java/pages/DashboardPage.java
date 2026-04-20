package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage
{
    WebDriver driver;
    public DashboardPage(WebDriver driver)
    {
        this.driver = driver;
    }

    //  Locators:
        By DashboardHeader = By.xpath("//h6[text()='Dashboard']");
    public boolean isDashboardVisible()
    {
        return driver.findElement(DashboardHeader).isDisplayed();
    }
}
