package io.cucumber.pages;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class SortableDataTablesPage extends Context {

    @FindBy(xpath = "//a[text(🙁'Sortable Data Tables']")
    private WebElement sortableDataTablesLink;

    @FindBy(xpath = "//*[@id='table1']/tbody/tr")
    private List<WebElement> example1Rows;

    public SortableDataTablesPage(Manager manager) {
        super(manager);
        PageFactory.initElements(getDriver(), this);
    }

    public void openSortableDataTablesPage() {
        sortableDataTablesLink.click();
    }

    public int getExample1RowCount() {
        return example1Rows.size();
    }
}