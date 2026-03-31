package io.cucumber.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.By;
import java.util.List;
import java.util.stream.Collectors;

public class Home extends Page {

    public Home(ChromeDriver driver) {
        super(driver);
        System.out.println("Homepage title is : " + getTitle().getText());
    }

    @FindBy(css = "h1")
    private WebElement title;

    public WebElement getTitle() {
        return title;
    }

    @FindBy(css = "ul li a")
    private List<WebElement> exampleLinks;

    public List<String> getLinkTexts() {
        return exampleLinks.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public void clickLink(String href) {
        driver.findElement(By.cssSelector("a[href='/" + href + "']")).click();
    }

    public void refresh() {
        driver.navigate().refresh();
        System.out.println("Refreshed page");
    }
}