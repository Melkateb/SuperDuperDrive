package com.udacity.jwdnd.course1.cloudstorage.util;

import java.util.Objects;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

public class WebElementUtil {

    public static boolean isPresent(WebElement webElement) {
        try {
            return Objects.nonNull(webElement.getTagName());
        } catch (NoSuchElementException exception) {
            return false;
        }
    }

}
