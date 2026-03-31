package io.cucumber.glue;

import io.cucumber.java.en.Then;
import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DataTables extends Context {

    public DataTables(Manager manager) {
        super(manager);
    }

    @Then("the table displays the expected results")
    public void verifyTable() {
        io.cucumber.pages.DataTables dataTable = new io.cucumber.pages.DataTables(getDriver());
        List<List<String>> actual = dataTable.getRowData();
        List<List<String>> expected = Arrays.asList(
                Arrays.asList("Smith", "John", "jsmith@gmail.com", "$50.00", "http://www.jsmith.com"),
                Arrays.asList("Bach", "Frank", "fbach@yahoo.com", "$51.00", "http://www.frank.com"),
                Arrays.asList("Doe", "Jason", "jdoe@hotmail.com", "$100.00", "http://www.jdoe.com"),
                Arrays.asList("Conway", "Tim", "tconway@earthlink.net", "$50.00", "http://www.timconway.com")
        );
        assertEquals(expected, actual);
    }
}
