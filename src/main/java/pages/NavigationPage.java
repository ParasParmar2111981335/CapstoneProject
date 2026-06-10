package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NavigationPage {

    WebDriver driver;

    public NavigationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "Udemy Courses")
    WebElement udemyCourses;

    @FindBy(linkText = "Online Trainings")
    WebElement onlineTraining;

    @FindBy(linkText = "Blog")
    WebElement blog;

    @FindBy(linkText = "PlaywrightPractice")
    WebElement playwrightPractice;

    public void openUdemyCourses() {

        udemyCourses.click();

        scrollPage();

        driver.navigate().back();
    }
 
    public void openOnlineTraining() {

        onlineTraining.click();

        scrollPage();

        driver.navigate().back();
    }

    public void openBlog() {

        blog.click();

        scrollPage();

        driver.navigate().back();
    }

    public void openPlaywrightPractice() {

        playwrightPractice.click();

        scrollPage();

        driver.navigate().back();
    }

    public void scrollPage() {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "window.scrollTo(0, document.body.scrollHeight)");

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
        }

        js.executeScript("window.scrollTo(0,0)");
    }
}