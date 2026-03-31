package io.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DataTables extends Page {

    public DataTables(ChromeDriver driver) {
        super(driver);
    }

    @FindBy(css = "#table1 tbody tr")
    private List<WebElement> rowData;

    public List<List<String>> getRowData() {
        return rowData.stream()
                .map(row -> row.findElements(By.tagName("td")))
                .map(cells -> Arrays.asList(
                        cells.get(0).getText(),
                        cells.get(1).getText(),
                        cells.get(2).getText(),
                        cells.get(3).getText(),
                        cells.get(4).getText()
                ))
                .collect(Collectors.toList());
    }
}