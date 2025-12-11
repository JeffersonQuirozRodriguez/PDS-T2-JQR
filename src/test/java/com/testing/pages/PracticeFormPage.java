package com.testing.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PracticeFormPage extends PageObject {
    private By firstNameField = By.id("firstName");
    private By lastNameField = By.id("lastName");
    private By emailField = By.id("userEmail");
    private By mobileField = By.id("userNumber");
    private By currentAddressField = By.id("currentAddress");

    private By submitButton = By.id("submit");
    // Modal
    private By modalWrapper = By.id("example-modal-sizes-title-lg");
    private By modalContent = By.cssSelector(".table-responsive td");


    public void openPage() {
        getDriver().get("https://demoqa.com/automation-practice-form");
    }

    public void enterFirstName(String name) {
        waitFor(ExpectedConditions.visibilityOfElementLocated(firstNameField));
        find(firstNameField).sendKeys(name);
    }

    public void enterLastName(String lastname) {
        find(lastNameField).sendKeys(lastname);
    }

    public void enterEmail(String email) {
        find(emailField).sendKeys(email);
    }

    public void selectGender(String gender) {
        String forValue = gender.equalsIgnoreCase("Male") ? "gender-radio-1"
                : gender.equalsIgnoreCase("Female") ? "gender-radio-2"
                : "gender-radio-3";

        By genderLabel = By.cssSelector("label[for=\"" + forValue + "\"]");

        waitFor(ExpectedConditions.elementToBeClickable(genderLabel));
        find(genderLabel).click();
    }

    public void enterMobile(String mobile) {
        find(mobileField).sendKeys(mobile);
    }

    public void selectHobby(String hobby) {
        String forValue = hobby.equalsIgnoreCase("Sports") ? "hobbies-checkbox-1"
                : hobby.equalsIgnoreCase("Reading") ? "hobbies-checkbox-2"
                : "hobbies-checkbox-3";

        By hobbyLabel = By.cssSelector("label[for=\"" + forValue + "\"]");

        waitFor(ExpectedConditions.elementToBeClickable(hobbyLabel));
        find(hobbyLabel).click();
    }

    public void enterAddress(String address) {
        find(currentAddressField).sendKeys(address);
    }

    public void clickSubmitJS() {
        WebElement btn = find(submitButton);
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("arguments[0].click();", btn);
    }

    public boolean isModalDisplayed() {
        waitFor(ExpectedConditions.visibilityOfElementLocated(modalWrapper));
        return find(modalWrapper).isDisplayed();
    }

    public String getModalTitle() {
        return find(modalWrapper).getText();
    }

    public String getModalName() {
        By nameValue = By.xpath("//td[text()='Student Name']/following-sibling::td");
        return find(nameValue).getText().trim();
    }

    public boolean modalShouldNotAppear() {
        return getDriver()
                .findElements(By.id("example-modal-sizes-title-lg"))
                .isEmpty();
    }

    private boolean isInvalid(By field) {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        WebElement element = find(field);
        return !(Boolean) js.executeScript("return arguments[0].checkValidity();", element);
    }

    public boolean requiredFieldsAreInvalid() {
        return isInvalid(firstNameField)
                && isInvalid(lastNameField)
                && isInvalid(mobileField);
    }
}