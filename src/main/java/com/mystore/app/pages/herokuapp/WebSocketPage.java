package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.exactValue;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

/** Echo form over a WebSocket: the server answers "Echo: &lt;message&gt;". */
public class WebSocketPage extends HerokuBasePage<WebSocketPage> {

    private final SelenideElement connectButton = $("#connect");
    private final SelenideElement disconnectButton = $("#disconnect");
    private final SelenideElement connection = $("#connection");
    private final SelenideElement messageField = $("#send-form #message");
    private final SelenideElement sendButton = $("#send-form #send");
    private final ElementsCollection received = $$("#messages li.received");
    private final ElementsCollection sent = $$("#messages li.sent");

    public WebSocketPage() {
        super("/websocket");
    }

    public WebSocketPage connect() {
        connectButton.click();
        connection.shouldHave(exactText("Connected"));
        return this;
    }

    public WebSocketPage disconnect() {
        disconnectButton.click();
        return this;
    }

    public WebSocketPage send(String message) {
        messageField.setValue(message);
        sendButton.click();
        messageField.shouldHave(exactValue(""));
        return this;
    }

    public WebSocketPage shouldHaveSent(String message) {
        sent.findBy(exactText(message)).shouldBe(visible);
        return this;
    }

    public WebSocketPage shouldHaveReceived(String message) {
        received.findBy(exactText(message)).shouldBe(visible);
        return this;
    }

    public WebSocketPage shouldShowConnection(String expected) {
        connection.shouldHave(exactText(expected));
        return this;
    }

    public WebSocketPage formShouldBeDisabled() {
        messageField.shouldBe(disabled);
        sendButton.shouldBe(disabled);
        return this;
    }
}
