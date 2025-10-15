package Maven.SeleniumProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class verify extends comman_methods {
    public String veri() {
        WebElement we = comman_methods.getDriver().findElement(By.className("complete-header"));
        String ao = we.getText();
        return ao;
    }
}
