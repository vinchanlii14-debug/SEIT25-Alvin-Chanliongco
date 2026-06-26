package io.cucumber.glue;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.pages.SortableDataTablesPage;
import org.junit.jupiter.api.Assertions;

public class SortableDataTablesSteps extends Context {

    private final SortableDataTablesPage sortableDataTablesPage;

    public SortableDataTablesSteps(Manager manager) {
        super(manager);
        sortableDataTablesPage = new SortableDataTablesPage(manager);
    }

    @When("the 'Sortable Data Tables' page is opened")
    public void thePageIsOpened(String pageName) {

        if (pageName.equals("Sortable Data Tables")) {
            sortableDataTablesPage.openSortableDataTablesPage();
        }
    }

    @Then("Example 1 table should display 4 results")
    public void example1TableShouldDisplay4Results() {

        Assertions.assertEquals(
                4,
                sortableDataTablesPage.getExample1RowCount(),
                "Example 1 table does not contain 4 rows."
        );
    }
}