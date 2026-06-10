package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;

public class GUIElementsTest extends BaseTest {

    private void pause(int seconds) {

        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void verifyGUIElements() {

        HomePage homePage = new HomePage(driver);

        
        homePage.enterName("Paras Parmar");
        pause(1);

        homePage.enterEmail("paras@gmail.com");
        pause(1);

        homePage.enterPhone("7876643411");
        pause(1);

        homePage.enterAddress("Shimla, Himachal Pradesh");
        pause(1);

        // Gender
        homePage.selectMale();
        pause(1);

        
        homePage.selectMonday();
        pause(2);

        homePage.selectTuesday();
        pause(2);

        homePage.selectWednesday();
        pause(2);

        
        homePage.selectCountry("India");
        pause(2);

        homePage.selectColor("Red");
        pause(2);

        homePage.selectSortedList("Cat");
        pause(1);

        // Date Pickers
        homePage.selectDatePicker1("06/06/2026");
        pause(2);

       // homePage.selectDatePicker2("06/06/2026");
        //pause(2);

        homePage.enterStartDate("01-06-2026");
        pause(2);

        homePage.enterEndDate("10-06-2026");
        pause(2);

        homePage.clickDateRangeSubmit();
        pause(3);

        // File Upload
        String file1 = System.getProperty("user.dir")
                + "/src/test/resources/testdata/sample.txt";

        String file2 = System.getProperty("user.dir")
                + "/src/test/resources/testdata/sample2.txt";

        homePage.uploadSingleFile(file1);
        pause(3);

        homePage.uploadMultipleFiles(file1, file2); 
        pause(3);

        // Slider
        homePage.moveSlider();
        pause(3);

        // Alerts
        homePage.handleSimpleAlert();
        pause(3);

        homePage.handleConfirmAlert();
        pause(3);

        homePage.handlePromptAlert("Paras");
        pause(3);

        
        homePage.mouseHover();
        pause(3);

        
        homePage.performDoubleClick();
        pause(3);

        Assert.assertEquals(
                homePage.getField2Text(),
                "Hello World!"
        );

        
        homePage.performDragAndDrop();
        pause(3);

        Assert.assertEquals(
                homePage.getDropMessage(),
                "Dropped!"
        );
    }
}