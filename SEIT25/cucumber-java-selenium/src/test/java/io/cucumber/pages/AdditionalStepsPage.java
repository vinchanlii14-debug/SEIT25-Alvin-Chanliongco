package io.cucumber.pages;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AdditionalStepsPage extends Context {
    private final WebDriverWait wait;
    @FindBy(xpath = "//*[@id=\"content\"]/ul/li[6]/a")
    private WebElement checkboxLink;

    @FindBy(xpath = "//*[@id=\"checkboxes\"]/input[1]")
    private WebElement checkbox1;

    @FindBy(xpath = "//*[@id=\"checkboxes\"]/input[2]")
    private WebElement checkbox2;

    public AdditionalStepsPage(Manager manager) {
        super(manager);
        PageFactory.initElements(getDriver(), this);
        wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
    }

    public void openCheckboxPage() {
        wait.until(ExpectedConditions.elementToBeClickable(checkboxLink));
        checkboxLink.click();
    }

    public void selectCheckbox() {
        wait.until(ExpectedConditions.elementToBeClickable(checkbox1));
        if (!checkbox1.isSelected()) {
            checkbox1.click();
        }
    }

    public void selectCheckbox2() {
        wait.until(ExpectedConditions.elementToBeClickable(checkbox2));
        if (!checkbox2.isSelected()) {
            checkbox2.click();
        }
    }

    public boolean isCheckbox1Selected(){
        wait.until(ExpectedConditions.visibilityOf(checkbox1));
      return checkbox1.isSelected();
    }
    public boolean isCheckbox2Selected(){
        wait.until(ExpectedConditions.visibilityOf(checkbox2));
        return checkbox2.isSelected();
    }
}

