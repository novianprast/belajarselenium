package cura;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class LoginPageTest {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeTest
    public void init(){
        System.setProperty("webdriver.chrome.driver", "D:/apps/chromedriver/chromedriver.exe");

        driver = new ChromeDriver();
        driver.navigate().to("https://ad1clar2-dhwc.adira.co.id:9080/adira-clar/");
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test (priority = 0)
    public void checkElement(){
        SoftAssert soft = new SoftAssert();
        try {
            WebElement version = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"zk_comp_3-cap\"]")));
            soft.assertEquals(version.getText(), "CLAR Login - Version 6.9.0", "Version mismatch !");
            soft.assertEquals(driver.findElement(By.xpath("//*[@id=\"zk_comp_55\"]")).getText(), "NIK :", "Label NIK mismatch !");
            soft.assertEquals(driver.findElement(By.xpath("//*[@id=\"zk_comp_58\"]")).getText(), "Password :", "Lable Password mismatch !");
            soft.assertEquals(driver.findElement(By.xpath("//*[@id=\"zk_comp_73-box\"]/tbody/tr[2]/td[2]")).getText(), "Login", "Label Button Login mismatch !");
            soft.assertEquals(driver.findElement(By.xpath("//*[@id=\"zk_comp_74-box\"]/tbody/tr[2]/td[2]")).getText(), "Clear", "Label Button msimatch !");
            soft.assertAll();
        } catch (AssertionError e){
            System.out.println("checkElement() " + e.getMessage());
        } catch (Exception e){
            System.out.println("Error" + e.getMessage());
        }
    }

    @Test (priority = 1)
    public void loginWithCorrectValues() throws InterruptedException {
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

    @Test (priority = 2)
    public void logOutTest(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"zk_comp_30-box\"]/tbody/tr[2]/td[2]"))).click();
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
