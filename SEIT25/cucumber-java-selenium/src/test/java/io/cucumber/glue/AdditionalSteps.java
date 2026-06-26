package io.cucumber.glue;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.pages.AdditionalStepsPage;
import org.junit.jupiter.api.Assertions;

public class AdditionalSteps extends Context {

    private final AdditionalStepsPage additionalStepsPage;

    public AdditionalSteps(Manager manager) {
        super(manager);
        additionalStepsPage = new AdditionalStepsPage(manager);

    }
    @When("Checkbox page is clicked")
    public void checkboxPageIsClicked(){
        additionalStepsPage.openCheckboxPage();
    }

    @And("User selects checkbox 1")
    public void userSelectsCheckbox1() {
        additionalStepsPage.selectCheckbox();
    }

    @Then("Checkbox 1 should be selected")
    public void checkbox1ShouldBeSelected(){
        Assertions.assertTrue(
                additionalStepsPage.isCheckbox1Selected()
        );
    }

    @And("User selects checkbox 2")
    public void userSelectsCheckbox2() {
        additionalStepsPage.selectCheckbox();
    }

    @Then("Checkbox 2 should be selected")
    public void checkbox2ShouldBeSelected(){
        Assertions.assertTrue(
                additionalStepsPage.isCheckbox1Selected()
        );
    }
}
