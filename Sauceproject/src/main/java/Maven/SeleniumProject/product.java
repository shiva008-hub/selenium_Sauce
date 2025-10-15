package Maven.SeleniumProject;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class product extends comman_methods {
    public boolean Z_A() {
        WebElement dropdown = comman_methods.getDriver().findElement(By.className("product_sort_container"));
        Select s = new Select(dropdown);
        s.selectByVisibleText("Name (Z to A)");  // fixed method name from selectByContainsVisibleText to selectByVisibleText

        List<String> EL = new ArrayList<>();
        List<String> AL = new ArrayList<>();
        EL.add("Test.allTheThings() T-Shirt (Red)");
        EL.add("Sauce Labs Onesie");
        EL.add("Sauce Labs Fleece Jacket");
        EL.add("Sauce Labs Bolt T-Shirt");
        EL.add("Sauce Labs Bike Light");
        EL.add("Sauce Labs Backpack");

        AL.add(comman_methods.getDriver().findElement(By.xpath("//div[@class=\"inventory_list\"]/div[1]/div[2]/div[1]/a/div")).getText());
        AL.add(comman_methods.getDriver().findElement(By.xpath("//div[@class=\"inventory_list\"]/div[2]/div[2]/div[1]/a/div")).getText());
        AL.add(comman_methods.getDriver().findElement(By.xpath("//div[@class=\"inventory_list\"]/div[3]/div[2]/div[1]/a/div")).getText());
        AL.add(comman_methods.getDriver().findElement(By.xpath("//div[@class=\"inventory_list\"]/div[4]/div[2]/div[1]/a/div")).getText());
        AL.add(comman_methods.getDriver().findElement(By.xpath("//div[@class=\"inventory_list\"]/div[5]/div[2]/div[1]/a/div")).getText());
        AL.add(comman_methods.getDriver().findElement(By.xpath("//div[@class=\"inventory_list\"]/div[6]/div[2]/div[1]/a/div")).getText());

        return EL.equals(AL);
    }

    public String addItem() {
        comman_methods.getDriver().findElement(By.xpath("//div[@class=\"inventory_list\"]/div[1]/div[2]/div[2]/button")).click();
        comman_methods.getDriver().findElement(By.className("shopping_cart_link")).click();
        String wb = comman_methods.getDriver().findElement(By.xpath("//div[@class=\"inventory_item_name\"]")).getText();
        return wb;
    }
}
