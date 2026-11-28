package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;

import java.io.File;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$;

public class FileUploadPage extends HerokuBasePage<FileUploadPage> {

    private final SelenideElement fileInput = $("#file-upload");
    private final SelenideElement uploadButton = $("#file-submit");
    private final SelenideElement heading = $("#content h3");
    private final SelenideElement uploadedFiles = $("#uploaded-files");

    public FileUploadPage() {
        super("/upload");
    }

    public FileUploadPage upload(File file) {
        fileInput.uploadFile(file);
        uploadButton.click();
        return this;
    }

    public FileUploadPage shouldShowUploaded(String fileName) {
        heading.shouldHave(exactText("File Uploaded!"));
        uploadedFiles.shouldHave(exactText(fileName));
        return this;
    }
}
