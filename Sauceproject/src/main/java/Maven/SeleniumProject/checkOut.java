package Maven.SeleniumProject;

import org.openqa.selenium.By;

public class checkOut extends comman_methods {
    public void Cout() {
        comman_methods.getDriver().findElement(By.id("first-name")).sendKeys("shiva");
        comman_methods.getDriver().findElement(By.id("last-name")).sendKeys("b");
        comman_methods.getDriver().findElement(By.id("postal-code")).sendKeys("123456");
        comman_methods.getDriver().findElement(By.id("continue")).click();
    }
}
