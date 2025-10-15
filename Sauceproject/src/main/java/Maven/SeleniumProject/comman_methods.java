package Maven.SeleniumProject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class comman_methods {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void launch_chrome(String url) {
        WebDriver wd = new ChromeDriver();
        wd.get(url);
        driver.set(wd);
    }

    public static void launch_edge(String url) {
        WebDriver wd = new EdgeDriver();
        wd.get(url);
        driver.set(wd);
    }

    public static void launch_firefox(String url) {
        WebDriver wd = new FirefoxDriver();
        wd.get(url);
        driver.set(wd);
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        WebDriver wd = driver.get();
        if (wd != null) {
            wd.quit();
            driver.remove();
        }
    }
}
