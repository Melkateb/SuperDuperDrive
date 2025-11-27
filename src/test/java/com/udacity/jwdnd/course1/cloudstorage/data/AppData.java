package com.udacity.jwdnd.course1.cloudstorage.data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public abstract class AppData {
    public static Map<String, Object> parseTableData(WebElement rowElement, List<WebElement> headers) {
        var map = new HashMap<String, Object>();
        var headersCopy = new ArrayList<>(headers);

        var dataColumn = rowElement.findElements(By.tagName("td"));
        var headerColumn = rowElement.findElement(By.tagName("th"));
        dataColumn.removeFirst();
        headersCopy.removeFirst();

        map.put(headersCopy.getFirst().getText().toLowerCase(), headerColumn.getText());
        headersCopy.removeFirst();
        while (headersCopy.size() > 0) {
            map.put(headersCopy.getFirst().getText().toLowerCase(), dataColumn.getFirst().getText());
            headersCopy.removeFirst();
            dataColumn.removeFirst();
        }

        return map;
    }
}