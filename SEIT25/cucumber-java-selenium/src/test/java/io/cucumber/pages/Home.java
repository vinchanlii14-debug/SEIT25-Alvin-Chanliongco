package io.cucumber.pages;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static java.sql.DriverManager.getDriver;

public class Home extends Context {

  public Home(Manager manager) {
    super(manager);
    PageFactory.initElements(getDriver(), this);
    System.out.println("Homepage title is : " + getTitle().getText());
  }

  @FindBy(css = "h1")
  private WebElement title;

  public WebElement getTitle() {
    return title;
  }

  public void refresh() {
    getDriver()
            .navigate().refresh();
    System.out.println("Refreshed page");
  }

  public void getBackToHom() {
    getDriver().get("https://the-internet.herokuapp.com/");
  }

}
