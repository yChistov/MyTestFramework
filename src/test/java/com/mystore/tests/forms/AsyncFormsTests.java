package com.mystore.tests.forms;

import com.mystore.app.pages.herokuapp.ChatPage;
import com.mystore.app.pages.herokuapp.SlowApiPage;
import com.mystore.app.pages.herokuapp.WebSocketPage;
import com.mystore.tests.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import java.util.UUID;

@Feature("Forms: async (API, WebSocket)")
public class AsyncFormsTests extends BaseTest {

    @Test
    @Description("Slow API form: call succeeds on the first attempt")
    public void slowApiSuccessTest() {
        new SlowApiPage().open()
                .configure(0, 0, "500", true)
                .callApi()
                .shouldShowStatus("Data loaded on attempt 1")
                .shouldHaveAttempts("200: Data loaded on attempt 1");
    }

    @Test
    @Description("Slow API form: retries recover from failing attempts")
    public void slowApiRetryTest() {
        new SlowApiPage().open()
                .configure(0, 2, "503", true)
                .callApi()
                .shouldShowStatus("Data loaded on attempt 3")
                .shouldHaveAttempts(
                        "503: Attempt 1 failed with 503",
                        "503: Attempt 2 failed with 503",
                        "200: Data loaded on attempt 3");
    }

    @Test
    @Description("Slow API form: without retries the first failure is final")
    public void slowApiNoRetryTest() {
        new SlowApiPage().open()
                .configure(0, 1, "429", false)
                .callApi()
                .shouldShowStatus("Gave up after 1 attempt (last status 429)")
                .shouldHaveAttempts("429: Attempt 1 failed with 429");
    }

    @Test
    @Description("WebSocket form: sent message is echoed back by the server")
    public void webSocketEchoTest() {
        new WebSocketPage().open()
                .connect()
                .send("Hello, socket")
                .shouldHaveSent("Hello, socket")
                .shouldHaveReceived("Echo: Hello, socket");
    }

    @Test
    @Description("WebSocket form: disconnect closes the socket and disables the form")
    public void webSocketDisconnectTest() {
        new WebSocketPage().open()
                .connect()
                .disconnect()
                .shouldShowConnection("Disconnected (code 1000: Closed by the page)")
                .formShouldBeDisabled();
    }

    @Test
    @Description("Chat forms: join a room, then the sent message comes back to the room")
    public void chatJoinAndSendTest() {
        // Unique room, so parallel runs never see each other's messages
        String room = "qa-" + UUID.randomUUID().toString().substring(0, 8);
        new ChatPage(room).open()
                .shouldNotAllowSendingBeforeJoin()
                .join("Ann")
                .nameShouldBeLocked("Ann")
                .shouldHaveNoticeAbout("Ann")
                .send("Hi everyone")
                .shouldHaveMessage("Ann", "Hi everyone");
    }
}
