package io.cucumber.pages;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BasicAuthPage extends Context{
    @FindBy(xpath = "//*[@id='content']/ul/li[3]/a")
    private WebElement basicAuthLink;

    public BasicAuthPage(Manager manager){
    super(manager);

        PageFactory.initElements(getDriver(), this);
    }

public void homePageIsOpened() {
    System.out.println("printing shared stash :" + getTestStash().toString());

}

public void basicAuthIsClicked() {
   basicAuthLink.click();
}

public void  validCredentialsAreEntered(){
    ((HasAuthentication)getDriver()).register(() ->new UsernameAndPassword("admin", "admin"));
    getDriver().get("https://the-internet.herokuapp.com/basic_auth");
}


}
