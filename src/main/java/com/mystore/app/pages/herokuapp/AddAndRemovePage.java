package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.util.stream.IntStream;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class AddAndRemovePage extends HerokuBasePage<AddAndRemovePage> {

    private final SelenideElement addElementBtn = $(".example button");
    private final ElementsCollection deleteBtnList = $$("#elements .added-manually");

    public AddAndRemovePage() {
        super("/add_remove_elements/");
    }

    public AddAndRemovePage addButtons(int number) {
        IntStream.range(0, number).forEach(i -> addElementBtn.click());
        return this;
    }

    public AddAndRemovePage removeAllButtons() {
        deleteBtnList.forEach(SelenideElement::click);
        return this;
    }

    public AddAndRemovePage shouldHaveDeleteButtons(int expectedCount) {
        deleteBtnList.shouldHave(size(expectedCount));
        return this;
    }
}
