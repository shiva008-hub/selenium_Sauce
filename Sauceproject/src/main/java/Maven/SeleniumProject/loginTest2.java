package Maven.SeleniumProject;

import org.openqa.selenium.By;

public class loginTest2 extends comman_methods {
    public void d_login() {
        comman_methods.getDriver().findElement(By.id("user-name")).sendKeys("problem_user");
        comman_methods.getDriver().findElement(By.id("password")).sendKeys("secret_sauce");
        comman_methods.getDriver().findElement(By.id("login-button")).click();
    }
}
