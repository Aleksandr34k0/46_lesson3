import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.cssValue;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class TextBoxTest extends TestBase{

    @Test
    //Проверка заполнения всех полей простой формы
    void successfullTextBoxTest() {
        open("https://demoqa.com/text-box");
        $("#userName").setValue("Aleksandr Melnikov");
        $("#userEmail").setValue("Melnikov@mail.ru");
        $("#currentAddress").setValue("city Moscow");
        $("#permanentAddress").setValue("city Tver");
        $("#submit").click();
        $("[id=output] [id=name]").shouldHave(text("Aleksandr Melnikov"));
        $("[id=output] [id=email]").shouldHave(text("Melnikov@mail.ru"));
        $("[id=output] [id=currentAddress]").shouldHave(text("city Moscow"));
        $("[id=output] [id=permanentAddress]").shouldHave(text("city Tver"));
    }

    @Test
        //Проверка заполнения минимум полей простой формы
    void successfullMinimumTest() {
        open("https://demoqa.com/text-box");
        $("#userName").setValue("Aleksandr");
        $("#submit").click();
        $("[id=name]").shouldHave(text("Aleksandr"));
    }

    @Test
        //негативный тест, заполнение Email
    void negativeTest() {
        open("https://demoqa.com/text-box");
        $("#userName").setValue("Aleksandr");
        $("#userEmail").setValue("Melnikov@mail");
        $("#submit").click();
        $("#userEmail").shouldHave(cssValue("border-bottom-color","rgba(255, 0, 0, 1)"));
    }
}
