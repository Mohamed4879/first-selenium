package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome!");
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        Thread.sleep(2000);
        //full screen
        driver.manage().window().fullscreen();
        Thread.sleep(2000);
        //set size
        Dimension Iphone_12pro = new Dimension(390, 844);
        driver.manage().window().setSize(Iphone_12pro);
        //get (go to specific link )
        driver.get("https://www.google.com");
        // get current url
       // driver.getCurrentUrl();
        //get title
//        driver.getTitle();
        System.out.println("Title: " + driver.getTitle());
        System.out.println("Current URL: " + driver.getCurrentUrl());
        //quit (close all tabs)
//      // driver.quit();
        //close (close the current tab only)
//     //  driver.close();
        //navigate back
        driver.get("https://www.google.com/chrome/next-steps.html");
        Thread.sleep(1000);
        driver.navigate().back();
        //navigate forward
        Thread.sleep(1000);
        driver.navigate().forward();
        Thread.sleep(1000);
        driver.navigate().refresh();


    }
}