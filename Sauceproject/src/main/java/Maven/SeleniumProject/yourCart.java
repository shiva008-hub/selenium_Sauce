package Maven.SeleniumProject;

import org.openqa.selenium.By;

public class yourCart extends comman_methods {
    public void ycart() {
        comman_methods.getDriver().findElement(By.id("checkout")).click();
    }
}
