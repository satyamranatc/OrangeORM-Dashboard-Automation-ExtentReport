package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginHelper
{
    public static void login(WebDriver driver)
    {
        driver.findElement(By.name("username")).sendKeys("admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }
}
