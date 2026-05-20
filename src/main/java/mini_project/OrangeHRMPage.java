package mini_project;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrangeHRMPage {
    
    WebDriver driver;

    public OrangeHRMPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locators maintained exactly from your original code
    @FindBy(xpath = "//button[text()='Contact Sales']")
    WebElement btnContactSales;

    @FindBy(xpath = "//button[normalize-space()='Allow all']")
    WebElement btnCookieAllow;

    @FindBy(name = "FullName")
    WebElement txtFullName;

    @FindBy(name = "Email")
    WebElement txtEmail;

    @FindBy(name = "Contact")
    WebElement txtContact;

    @FindBy(name = "JobTitle")
    WebElement txtJobTitle;

    @FindBy(name = "NoOfEmployees")
    WebElement drpNoOfEmployees;

    @FindBy(name = "CompanyName")
    WebElement txtCompanyName;

    @FindBy(name = "Country")
    WebElement drpCountry;

    @FindBy(name = "Comment")
    WebElement txtComment;

    // Actions
    public void clickContactSales() { btnContactSales.click(); }

    public void handleCookies() {
        try {
            btnCookieAllow.click();
        } catch (Exception e) {
            System.out.println("Cookie banner not displayed");
        }
    }

    public void fillContactForm(String name, String email, String phone, String job, String empCount, String company, String countryName) {
        txtFullName.sendKeys(name);
        txtEmail.sendKeys(email);
        txtContact.sendKeys(phone);
        txtJobTitle.sendKeys(job);
        drpNoOfEmployees.sendKeys(empCount);
        txtCompanyName.sendKeys(company);
        drpCountry.sendKeys(countryName);
        drpCountry.sendKeys(Keys.ENTER);
    }

    public void enterComment(String message) {
        txtComment.sendKeys(message);
    }
}