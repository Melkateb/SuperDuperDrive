package com.udacity.jwdnd.course1.cloudstorage;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import com.udacity.jwdnd.course1.cloudstorage.util.NameGenerator;
import com.udacity.jwdnd.course1.cloudstorage.util.TestPageControlUtil;

import io.github.bonigarcia.wdm.WebDriverManager;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class NoteTest {

    @LocalServerPort
    private int port;
    private static WebDriver driver;
    private String username;
    private String password;
    private boolean isUserCreated = false;

    @BeforeAll
    public static void beforeAll() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @AfterAll
    public static void afterAll() {
        driver.quit();
    }

    @BeforeEach
    public void beforeEach() {
        if (!isUserCreated) {
            username = NameGenerator.generateName("NF-");
            password = "1234";
            TestPageControlUtil.createUser(driver, port, username, password);
            isUserCreated = true;
        }
        TestPageControlUtil.ensureLoginPage(driver, port);
    }

    @Test
    @Timeout(value = 15, unit = TimeUnit.SECONDS)
    public void testNoteCreation() {
        var homePage = TestPageControlUtil.loginUser(driver, username, password);
        var title = NameGenerator.generateName(8);
        var description = NameGenerator.generateName(16);
        homePage.goToNoteTab();
        Assertions.assertTrue(homePage.createNote(title, description));
        var noteDataOpt = homePage.searchForNote(title, description);
        Assertions.assertTrue(noteDataOpt.isPresent());
        var noteData = noteDataOpt.get();
        Assertions.assertTrue(noteData.getDescription().equals(description));
        Assertions.assertTrue(noteData.getTitle().equals(title));
    }

    @Test
    @Timeout(value = 15, unit = TimeUnit.SECONDS)
    public void testNoteEditing() {
        var homePage = TestPageControlUtil.loginUser(driver, username, password);
        var title = NameGenerator.generateName(8);
        var description = NameGenerator.generateName(16);
        homePage.goToNoteTab();
        Assertions.assertTrue(homePage.createNote(title, description));
        var newTitle = NameGenerator.generateName(8);
        var newDescription = NameGenerator.generateName(16);
        Assertions.assertTrue(homePage.editNote(title, description, newTitle, newDescription));
        Assertions.assertTrue(homePage.searchForNote(newTitle, newDescription).isPresent());
        Assertions.assertTrue(homePage.searchForNote(title, description).isEmpty());
    }

    @Test
    @Timeout(value = 15, unit = TimeUnit.SECONDS)
    public void testNoteDeletion() {
        var homePage = TestPageControlUtil.loginUser(driver, username, password);
        var title = NameGenerator.generateName(8);
        var description = NameGenerator.generateName(16);
        homePage.goToNoteTab();
        Assertions.assertTrue(homePage.createNote(title, description));
        Assertions.assertTrue(homePage.searchForNote(title, description).isPresent());
        Assertions.assertTrue(homePage.deleteNote(title, description));
        Assertions.assertTrue(homePage.searchForNote(title, description).isEmpty());
    }
}
