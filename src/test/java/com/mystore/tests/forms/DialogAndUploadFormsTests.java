package com.mystore.tests.forms;

import com.mystore.app.pages.herokuapp.DialogPage;
import com.mystore.app.pages.herokuapp.FileUploadPage;
import com.mystore.app.pages.herokuapp.ShadowDomRatingFormPage;
import com.mystore.tests.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Feature("Forms: dialog, upload, shadow DOM")
public class DialogAndUploadFormsTests extends BaseTest {

    @Test
    @Description("File chosen in the upload form is received by the server")
    public void fileUploadTest() throws IOException {
        Path file = Files.createTempFile("upload-test-", ".txt");
        Files.writeString(file, "Uploaded by MyTestFramework");
        File upload = file.toFile();
        upload.deleteOnExit();

        new FileUploadPage().open()
                .upload(upload)
                .shouldShowUploaded(upload.getName());
    }

    @Test
    @Description("Modal dialog form: Confirm returns the button value and the typed name")
    public void dialogConfirmTest() {
        new DialogPage().open()
                .openModal()
                .enterName("Ann")
                .confirm()
                .shouldShowResult("Modal dialog closed with: confirm (name: Ann)");
    }

    @Test
    @Description("Modal dialog form: Cancel closes it with the cancel value")
    public void dialogCancelTest() {
        new DialogPage().open()
                .openModal()
                .cancel()
                .shouldShowResult("Modal dialog closed with: cancel");
    }

    @Test
    @Description("Modal dialog form: Escape closes it without an answer")
    public void dialogEscapeTest() {
        new DialogPage().open()
                .openModal()
                .enterName("Ann")
                .closeWithEscape()
                .shouldShowResult("Modal dialog closed with Escape");
    }

    @Test
    @Description("Shadow DOM rating form: submitting without a rating is refused")
    public void ratingRequiredTest() {
        new ShadowDomRatingFormPage().open()
                .enterName("Ann")
                .submit()
                .shouldShowResult("Error: Pick a rating");
    }

    @Test
    @Description("Shadow DOM rating form: stars inside the shadow root set the form value")
    public void ratingSubmitTest() {
        new ShadowDomRatingFormPage().open()
                .enterName("Ann")
                .rate(4)
                .shouldShowStar(4, true)
                .shouldShowStar(5, false)
                .submit()
                .shouldShowResult("Submitted name: Ann, rating: 4");
    }
}
