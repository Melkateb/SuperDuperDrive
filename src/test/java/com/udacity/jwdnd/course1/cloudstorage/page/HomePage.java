package com.udacity.jwdnd.course1.cloudstorage.page;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.udacity.jwdnd.course1.cloudstorage.data.AppData;
import com.udacity.jwdnd.course1.cloudstorage.data.CredentialData;
import com.udacity.jwdnd.course1.cloudstorage.data.FileData;
import com.udacity.jwdnd.course1.cloudstorage.data.NoteData;
import com.udacity.jwdnd.course1.cloudstorage.util.PageGenerationUtil;

public class HomePage {

    @FindBy(id = "nav-files-tab")
    private WebElement filesTab;
    @FindBy(id = "nav-notes-tab")
    private WebElement notesTab;
    @FindBy(id = "nav-credentials-tab")
    private WebElement credentialsTab;

    @FindBy(id = "fileUpload")
    private WebElement fileUploadInput;
    @FindBy(id = "uploadButton")
    private WebElement fileUploadButton;

    @FindBy(id = "note-create-button")
    private WebElement noteCreateButton;
    @FindBy(id = "note-title")
    private WebElement noteTitleInput;
    @FindBy(id = "note-description")
    private WebElement noteDescriptionInput;
    @FindBy(id = "noteSubmit")
    private WebElement noteSubmitButton;

    @FindBy(id = "credential-create-button")
    private WebElement credentialCreateButton;
    @FindBy(id = "credential-url")
    private WebElement credentialUrlInput;
    @FindBy(id = "credential-username")
    private WebElement credentialUsernameInput;
    @FindBy(id = "credential-password")
    private WebElement credentialPasswordInput;
    @FindBy(id = "credentialSubmitVisible")
    private WebElement credentialSubmitButton;

    @FindBy(css = "div#logoutDiv form button")
    private WebElement logoutButton;

    private List<HomeRowElements> noteRows;
    private List<HomeRowElements> credentialRows;

    private final WebDriver webDriver;

    public HomePage(WebDriver webDriver) {
        super();
        PageFactory.initElements(webDriver, this);
        this.webDriver = webDriver;
    }

    public Optional<LoginPage> logout() {
        logoutButton.click();
        var loginBody = PageGenerationUtil.waitForPageElement(webDriver, "login-body");
        return loginBody.isEmpty() ? Optional.empty() : Optional.of(new LoginPage(webDriver));
    }

    public void goToNoteTab() {
        notesTab.click();
        WebDriverWait waitDriver = new WebDriverWait(webDriver, Duration.ofMillis(500));
        waitDriver.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-notes")));
    }

    public void goToCredentialTab() {
        credentialsTab.click();
        WebDriverWait waitDriver = new WebDriverWait(webDriver, Duration.ofMillis(500));
        waitDriver.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-credentials")));
    }

    public boolean createNote(String title, String description) {
        noteCreateButton.click();
        WebDriverWait waitDriver = new WebDriverWait(webDriver, Duration.ofMillis(2000));
        waitDriver.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("noteModal")));
        noteDescriptionInput.sendKeys(description);
        noteTitleInput.sendKeys(title);
        noteSubmitButton.submit();

        waitDriver.until(ExpectedConditions.invisibilityOfElementLocated(
                By.id("noteModal")));
        return searchForNoteElement(title, description).isPresent();
    }

    public boolean editNote(String previousTitle, String previousDescription, String title, String description) {
        var noteElementOpt = searchForNoteElement(previousTitle, previousDescription);
        if (noteElementOpt.isEmpty())
            return false;
        var noteElement = noteElementOpt.get();
        noteElement.edit();
        WebDriverWait waitDriver = new WebDriverWait(webDriver, Duration.ofMillis(2000));
        waitDriver.until(ExpectedConditions.visibilityOfElementLocated(By.id("noteModal")));
        noteDescriptionInput.clear();
        noteDescriptionInput.sendKeys(description);
        noteTitleInput.clear();
        noteTitleInput.sendKeys(title);
        noteSubmitButton.submit();
        waitDriver.until(ExpectedConditions.invisibilityOfElementLocated(By.id("noteModal")));

        var previousNote = searchForNoteElement(previousTitle, previousDescription);
        var newNote = searchForNoteElement(title, description);

        return previousNote.isEmpty() && newNote.isPresent();
    }

    public boolean deleteNote(String title, String description) {
        var noteElementOpt = searchForNoteElement(title, description);
        if (noteElementOpt.isEmpty())
            return false;
        var noteElement = noteElementOpt.get();
        noteElement.delete();
        try {
            Thread.sleep(Duration.ofSeconds(1));
        } catch (InterruptedException exception) {
            return false;
        }
        return searchForNoteElement(title, description).isEmpty();
    }

    public boolean createCredential(String url, String username, String password) {
        credentialCreateButton.click();
        WebDriverWait waitDriver = new WebDriverWait(webDriver, Duration.ofMillis(2000));
        waitDriver.until(ExpectedConditions.visibilityOfElementLocated(By.id("credentialModal")));

        credentialUrlInput.sendKeys(url);
        credentialUsernameInput.sendKeys(username);
        credentialPasswordInput.sendKeys(password);
        credentialSubmitButton.click();

        waitDriver.until(ExpectedConditions.invisibilityOfElementLocated(By.id("credentialModal")));
        return searchForCredentialElement(url, username).isPresent();
    }

    public boolean editCredential(CredentialData previousCredential, CredentialData newCredential) {
        var credElementOpt = searchForCredentialElement(
                previousCredential.getUrl(), previousCredential.getUsername());
        if (credElementOpt.isEmpty())
            return false;

        var credElement = credElementOpt.get();
        credElement.edit();
        WebDriverWait waitDriver = new WebDriverWait(webDriver, Duration.ofMillis(2000));
        waitDriver.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("credentialModal")));
        credentialUrlInput.clear();
        credentialUrlInput.sendKeys(newCredential.getUrl());
        credentialUsernameInput.clear();
        credentialUsernameInput.sendKeys(newCredential.getUsername());
        credentialPasswordInput.clear();
        credentialPasswordInput.sendKeys(newCredential.getPassword());
        credentialSubmitButton.click();
        waitDriver.until(ExpectedConditions.invisibilityOfElementLocated(
                By.id("credentialModal")));

        var previousCredResult = searchForCredentialElement(previousCredential.getUrl(),
                previousCredential.getUsername());
        var newCredResult = searchForCredentialElement(newCredential.getUrl(), newCredential.getUsername());
        return previousCredResult.isEmpty() && newCredResult.isPresent();
    }

    public boolean deleteCredential(CredentialData credential) {
        var credElementOpt = searchForCredentialElement(
                credential.getUrl(), credential.getUsername());
        if (credElementOpt.isEmpty())
            return false;
        var credElement = credElementOpt.get();
        credElement.delete();
        try {
            Thread.sleep(Duration.ofSeconds(1));
        } catch (InterruptedException exception) {
            return false;
        }
        return searchForCredentialElement(credential.getUrl(), credential.getUsername()).isEmpty();
    }

    public Optional<NoteData> searchForNote(String title, String description) {
        var noteElement = searchForNoteElement(title, description);
        return noteElement.isEmpty() ? Optional.empty() : Optional.of((NoteData) (noteElement.get().getData()));
    }

    public Optional<CredentialData> searchForCredential(String url, String username) {
        var credentialElement = searchForCredentialElement(url, username);
        return credentialElement.isEmpty() ? Optional.empty()
                : Optional.of((CredentialData) (credentialElement.get().getData()));
    }

    private Optional<HomeRowElements> searchForNoteElement(String title, String description) {
        noteRows = new ArrayList<>();
        populateRow(noteRows, "noteTable");
        var noteDataList = noteRows.stream()
                .filter(noteRow -> {
                    var noteData = (NoteData) noteRow.getData();
                    return noteData.getDescription().equals(description) && noteData.getTitle().equals(title);
                }).toList();

        if (noteDataList.isEmpty())
            return Optional.empty();

        return Optional.of(noteDataList.getFirst());
    }

    private Optional<HomeRowElements> searchForCredentialElement(String url, String username) {
        credentialRows = new ArrayList<>();
        populateRow(credentialRows, "credentialTable");
        var credentialDataList = credentialRows.stream()
                .filter(credentialRow -> {
                    var credentialData = (CredentialData) credentialRow.getData();
                    return credentialData.getUrl().equals(url) && credentialData.getUsername().equals(username);
                }).toList();

        if (credentialDataList.isEmpty())
            return Optional.empty();

        return Optional.of(credentialDataList.getFirst());
    }

    private void populateRow(List<HomeRowElements> dataRow, String tableId) {
        WebElement fileTable = webDriver.findElement(
                By.cssSelector("div.table-responsive table#" + tableId));
        List<WebElement> fileTableHeaders = fileTable.findElements(
                By.cssSelector("thead th"));
        List<WebElement> fileTableRows = fileTable.findElements(
                By.cssSelector("tbody tr"));
        for (var fileTableRow : fileTableRows) {
            dataRow.add(new HomeRowElements(fileTableRow, fileTableHeaders));
        }
    }
}

class HomeRowElements {

    private WebElement editButton;
    private WebElement deleteButton;
    AppData data;

    public HomeRowElements(WebElement rowElement, List<WebElement> tableHeaders) {
        this.editButton = rowElement.findElement(By.cssSelector("td button.btn-success"));
        this.deleteButton = rowElement.findElement(By.cssSelector("td a.btn-danger"));
        var mapData = AppData.parseTableData(rowElement, tableHeaders);
        if (FileData.isMappable(mapData)) {
            data = FileData.getFromMap(mapData);
        } else if (NoteData.isMappable(mapData)) {
            data = NoteData.getFromMap(mapData);
        } else if (CredentialData.isMappable(mapData)) {
            data = CredentialData.getFromMap(mapData);
        }
    }

    public AppData getData() {
        return data;
    }

    public void edit() {
        editButton.click();
    }

    public void delete() {
        deleteButton.click();
    }
}
