package io.cucumber.glue;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.pages.BasicAuthPage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;

public class BasicAuthSteps extends Context {
    public BasicAuthSteps (Manager manager){
        super(manager);}

    @When("Home page is opened")
    public void homePageIsOpened() {
        System.out.println("printing shared stash :" + getTestStash().toString());

    }

    @Then("Basic Auth' is clicked")
    public void basicAuthIsClicked() {
        getDriver().findElement(By.xpath("//*[@id='content']/ul/li[3]/a")).click();
    }


    @And("Valid credentials for user and pass is entered")
    public void  validCredentialsAreEntered(){
        ((HasAuthentication)getDriver()).register(() ->new UsernameAndPassword("admin", "admin"));
        getDriver().get("https://the-internet.herokuapp.com/basic_auth");
    }
}
