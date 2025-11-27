package com.udacity.jwdnd.course1.cloudstorage.util;

import java.time.Duration;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PageGenerationUtil {

    public static Optional<WebElement> waitForPageElement(WebDriver webDriver, String htmlBodyId){
        WebDriverWait waitDriver = new WebDriverWait(webDriver, Duration.ofSeconds(2));
        try{
            WebElement bodyElement = waitDriver.until(
                driver -> driver.findElement(By.id(htmlBodyId)));
            return Optional.of(bodyElement);
        }catch(TimeoutException exception){
            return Optional.empty();
        }
    }
}
