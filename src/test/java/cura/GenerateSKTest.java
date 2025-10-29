package cura;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import javax.swing.*;
import java.time.Duration;

public class GenerateSKTest {
    WebDriver driver;

    WebDriverWait wait;

    @BeforeTest
    public void init(){
        System.setProperty("webdriver.chrome.driver", "D:/apps/chromedriver/chromedriver.exe");
        driver = new ChromeDriver();
        driver.navigate().to("xxxx"); //alamat web
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(180));
    }

    @Test(priority = 0)
    public void loginWithCorrectValues() {
        try{
            SoftAssert soft = new SoftAssert();
            driver.findElement(By.xpath("//*[@id=\"zk_comp_56\"]")).click();
            driver.findElement(By.xpath("//*[@id=\"zk_comp_56\"]")).sendKeys("10011717");
            driver.findElement(By.xpath("//*[@id=\"zk_comp_59\"]")).click();
            driver.findElement(By.xpath("//*[@id=\"zk_comp_59\"]")).sendKeys("Adiratest2023!");
            driver.findElement(By.xpath("//*[@id=\"zk_comp_73-box\"]/tbody/tr[2]/td[2]")).click();
            WebElement labelCabang = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"zk_comp_64\"]")));
            soft.assertEquals(labelCabang.getText(), "Cabang :", "Label Cabang mismatch !");
            driver.findElement(By.xpath("//*[@id=\"zk_comp_65-btn\"]")).click();
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"zk_comp_80\"]/td[2]"))).click();
            soft.assertEquals(driver.findElement(By.xpath("//*[@id=\"zk_comp_77-box\"]/tbody/tr[2]/td[2]")).getText(), "Pilih", "Label Button Pilih mismatch");
            driver.findElement(By.xpath("//*[@id=\"zk_comp_77-box\"]/tbody/tr[2]/td[2]")).click();
            soft.assertAll();
        }catch (AssertionError a){
            System.err.println("loginWithCorrectValues() "+ a.getMessage());
        }catch (Exception e){
            System.err.println("Error : " + e.getMessage());
        }

    }

    @Test(priority = 1)
    public void opnenModuleAktiftasEksekutor() {
        WebElement menu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"zk_comp_37-b\"]")));

        Actions actions = new Actions(driver);
        actions.moveToElement(menu).pause(Duration.ofMillis(500)).perform();
        WebElement subMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"zk_comp_247-a\"]")));
        actions.moveToElement(subMenu).pause(Duration.ofMillis(500)).perform();
        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"zk_comp_322-a\"]")));
        form.click();
    }

    @Test(priority = 2)
    public void checkElement() {

    }

    @AfterTest
    public void closeBrowser(){
        try{
            if (driver != null){
                driver.quit();
            }
        }catch (AssertionError e){
            System.err.println(e.getMessage());
        }catch (Exception e){
            System.err.println("Error : " + e.getMessage());
        }
    }
}
