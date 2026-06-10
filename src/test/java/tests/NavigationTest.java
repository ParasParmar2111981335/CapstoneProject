package tests;

import org.testng.annotations.Test;

import base.BaseTest;  
import pages.NavigationPage;

public class NavigationTest extends BaseTest {

    private void pause(int seconds) {

        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void verifyNavigationLinks() {

        NavigationPage nav = new NavigationPage(driver);

        nav.openUdemyCourses();
        pause(3);

        nav.openOnlineTraining();
        pause(3);

        nav.openBlog();
        pause(3);

        nav.openPlaywrightPractice();
        pause(3);
    }
}