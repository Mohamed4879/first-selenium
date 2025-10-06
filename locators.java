package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locators {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver  driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");
       driver.findElement(By.className("ico-register")).click();
       //by id
        driver.findElement(By.id("gender-male")).click();
        //by name
        driver.findElement(By.name("LastName")).sendKeys("selem");
        //by xpath (//taqname([@attribute="value"])
        driver.findElement(By.xpath("//input[@name=\"FirstName\"]")).sendKeys("mohamed");
        driver.findElement(By.xpath("//input[@id=\"Email\"]")).sendKeys("mohamed.ayman2995@gmail.com");
        // by css selector (tagname[attribute ="value" ])
        driver.findElement(By.cssSelector("input[name=\"Company\"]")).sendKeys("marvel");
        //find by link text , partial link text
        driver.findElement(By.linkText("Log in")).click();
        Thread.sleep(2000);
        driver.findElement(By.partialLinkText("Wishlist")).click();
//            driver.quit();

    }
}
