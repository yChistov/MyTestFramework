package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.exactValue;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

/** Join form + send form of a WebSocket chat room. */
public class ChatPage extends HerokuBasePage<ChatPage> {

    private final SelenideElement status = $("#status");
    private final SelenideElement nameField = $("#join-form #name");
    private final SelenideElement joinButton = $("#join");
    private final SelenideElement messageField = $("#send-form #message");
    private final SelenideElement sendButton = $("#send");
    private final ElementsCollection messages = $$("#messages li.message");
    private final ElementsCollection notices = $$("#messages li.notice");

    /**
     * @param room letters, digits, - or _. Use a unique room per test: everyone in the
     *             same room (including parallel test runs) sees each other's messages.
     */
    public ChatPage(String room) {
        super("/chat?room=" + room);
    }

    public ChatPage join(String name) {
        // The page enables Join only once the socket is connected
        status.shouldHave(exactText("Connected"));
        nameField.setValue(name);
        joinButton.click();
        messageField.shouldBe(enabled);
        return this;
    }

    public ChatPage send(String text) {
        messageField.setValue(text);
        sendButton.click();
        return this;
    }

    public ChatPage shouldHaveMessage(String author, String text) {
        messages.findBy(exactText(author + ": " + text)).shouldBe(visible);
        return this;
    }

    public ChatPage shouldHaveNoticeAbout(String name) {
        notices.findBy(text(name)).shouldBe(visible);
        return this;
    }

    public ChatPage shouldNotAllowSendingBeforeJoin() {
        status.shouldHave(exactText("Connected"));
        messageField.shouldBe(disabled);
        sendButton.shouldBe(disabled);
        return this;
    }

    public ChatPage nameShouldBeLocked(String name) {
        nameField.shouldBe(disabled).shouldHave(exactValue(name));
        return this;
    }
}
