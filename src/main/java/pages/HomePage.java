package pages;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.interactions.Actions;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    

    @FindBy(id = "name")
    WebElement name;

    @FindBy(id="email")
    WebElement email;

    @FindBy(id="phone")
    WebElement phone;

    @FindBy(id="textarea")
    WebElement address;

    

    @FindBy(id = "male")
    WebElement maleRadio;

    @FindBy(id = "female")
    WebElement femaleRadio;

    

    @FindBy(id="monday")
    WebElement monday;

    @FindBy(id="tuesday")
    WebElement tuesday;

    @FindBy(id="wednesday")
    WebElement wednesday;

    

    @FindBy(id="country")
    WebElement country;
    public void selectCountry(String countryName) {

        Select select = new Select(country);

        select.selectByVisibleText(countryName);
    }

    @FindBy(id="colors")
    WebElement colors;
    public void selectColor(String color) {

        Select select = new Select(colors);

        select.selectByVisibleText(color);
    }
    
    

    @FindBy(id="animals")
    WebElement sortedList;
    public void selectSortedList(String value) {

        Select select = new Select(sortedList);

        select.selectByVisibleText(value);
    }

    

    @FindBy(id="datepicker")
    WebElement datePicker1;
    public void selectDatePicker1(String date) {
    	datePicker1.clear();
        datePicker1.sendKeys(date);
    }
    
    @FindBy(id = "txtDate")
    WebElement datePicker2;
    public void selectDatePicker2(String date) {

        
        datePicker2.sendKeys(date);
    }
    
    @FindBy(id = "start-date")
    WebElement startDate;

    @FindBy(id = "end-date")
    WebElement endDate;

    @FindBy(xpath = "//button[text()='Submit']")
    WebElement submitButton;
    public void enterStartDate(String date) {

        startDate.clear();
        startDate.sendKeys(date);
    }

    public void enterEndDate(String date) {

        endDate.clear();
        endDate.sendKeys(date);
    }

    public void clickDateRangeSubmit() {

        submitButton.click();
    }

    

    @FindBy(id="singleFileInput")
    WebElement singleFileUpload; 
    public void uploadSingleFile(String filePath) {

    	singleFileUpload.sendKeys(filePath);
    }
    
    @FindBy(id = "multipleFilesInput")
    WebElement multipleFileUpload;
    public void uploadMultipleFiles(String file1,
            String file2) {

    	multipleFileUpload.sendKeys(file1 + "\n" + file2);
}
    

    @FindBy(id = "slider-range")
    WebElement slider; 
    public void moveSlider() {

        Actions action = new Actions(driver);

        action.dragAndDropBy(slider, 50, 0).perform();
    } 

   

    @FindBy(id = "alertBtn")
    WebElement alertButton;

    @FindBy(id = "confirmBtn")
    WebElement confirmAlertButton;

    @FindBy(id = "promptBtn")
    WebElement promptAlertButton;
    public void handleSimpleAlert() {

        alertButton.click();

        driver.switchTo().alert().accept();
    }

    public void handleConfirmAlert() {

        confirmAlertButton.click();

        driver.switchTo().alert().accept();
    }

    public void handlePromptAlert(String text) {

        promptAlertButton.click();

        driver.switchTo().alert().sendKeys(text);

        driver.switchTo().alert().accept();
    }

    
    @FindBy(xpath = "//button[text()='Point Me']")
    WebElement hoverElement;

    @FindBy(xpath = "//a[text()='Mobiles']")
    WebElement mobilesOption;

    @FindBy(xpath = "//a[text()='Laptops']")
    WebElement laptopsOption;
    public void mouseHover() {

        Actions action = new Actions(driver);

        action.moveToElement(hoverElement).perform();
    }

    public void hoverAndClickMobile() {

        Actions action = new Actions(driver);

        action.moveToElement(hoverElement)
              .click(mobilesOption)
              .perform();
    }

    public void hoverAndClickLaptop() {

        Actions action = new Actions(driver);

        action.moveToElement(hoverElement)
              .click(laptopsOption)
              .perform();
    }

    @FindBy(xpath = "//button[text()='Copy Text']")
    WebElement doubleClickButton;

    @FindBy(id = "field2")
    WebElement field2;

    public void performDoubleClick() {

        Actions action = new Actions(driver);

        action.doubleClick(doubleClickButton).perform();
    }

    public String getField2Text() {

        return field2.getAttribute("value");
    }

    

    @FindBy(id = "draggable")
    WebElement source;

    @FindBy(id = "droppable")
    WebElement target;

    public void performDragAndDrop() {

        Actions action = new Actions(driver);

        action.dragAndDrop(source, target).perform();
    }

    public String getDropMessage() {

        return target.getText();
    }

    

    public void enterName(String value) {
        name.sendKeys(value);
    }

    public void enterEmail(String value) {
        email.sendKeys(value);
    }

    public void enterPhone(String value) {
        phone.sendKeys(value);
    }

    public void enterAddress(String value) {
        address.sendKeys(value);
    }

    public void selectMale() {

        try {
            
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView(true);", maleRadio);

            Thread.sleep(500); 

            
            maleRadio.click();

        } catch (Exception e) {

            
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", maleRadio);
        }
    }

    public void selectFemale() {
        femaleRadio.click();
    }

    public void selectMonday() {
        monday.click();
    }

    public void selectTuesday() {
        tuesday.click();
    }

    public void selectWednesday() {
        wednesday.click();
    }
    

   
}