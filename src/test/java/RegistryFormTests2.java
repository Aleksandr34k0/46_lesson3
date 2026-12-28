import com.codeborne.selenide.ClickOptions;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class RegistryFormTests2 extends TestBase{

    @Test
    //Тест на заполнение обязательных полей
    void registryFormRequiredFieldsOnlyTest() {
        open("https://demoqa.com/automation-practice-form");
        $("#firstName").setValue("Aleksandr");
        $("#lastName").setValue("Melnikov");
        $("#userEmail").setValue("Melnikov@mail.ru");
        $("#gender-radio-1").click();
        $("#userNumber").setValue("9607103030");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__year-select").click();
        $(byText("1990")).click();
        $(".react-datepicker__month-select").click();
        $(byText("June")).click();
        $(".react-datepicker__day--021").click();
        $("#submit").click(ClickOptions.usingJavaScript());
        $("[class=modal-header]").shouldHave(text("Thanks for submitting the form"));
        $("[class=modal-body]").shouldHave(text("Aleksandr Melnikov"),
                                text("Male"),
                text("9607103030"),
                text("21 June,1990"));
        $("#closeLargeModal").click();
        $("Body").pressEscape();
    }

    @Test
    //Проверка корректности заполнения телефонного номера
    void unsuccessfulNumberTests (){
        open("https://demoqa.com/automation-practice-form");
        $("#firstName").setValue("Aleksandr");
        $("#lastName").setValue("Melnikov");
        $("#gender-radio-1").click();
        $("#userNumber").setValue("960710303");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__year-select").click();
        $(byText("1990")).click();
        $(".react-datepicker__month-select").click();
        $(byText("June")).click();
        $(".react-datepicker__day--021").click();
        $("#submit").click(ClickOptions.usingJavaScript());
        $("#userNumber").shouldHave(cssValue("border-bottom-color","rgba(220, 53, 69, 1)"));
    }

    @Test
        //Проверка корректности заполнения Email
    void unsuccessfulEmailTests (){
        open("https://demoqa.com/automation-practice-form");
        $("#firstName").setValue("Aleksandr");
        $("#lastName").setValue("Melnikov");
        $("#gender-radio-1").click();
        $("#userEmail").setValue("Melnikov@mail.r");
        $("#userNumber").setValue("9607103039");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__year-select").click();
        $(byText("1990")).click();
        $(".react-datepicker__month-select").click();
        $(byText("June")).click();
        $(".react-datepicker__day--021").click();
        $("#submit").click(ClickOptions.usingJavaScript());
        $("#userEmail").shouldHave(cssValue("border-bottom-color","rgba(220, 53, 69, 1)"));
    }

    @Test
        //Проверка заполнения обязательного поля lastName
    void unsuccessfulLastNameTests (){
        open("https://demoqa.com/automation-practice-form");
        $("#firstName").setValue("Aleksandr");
        $("#gender-radio-1").click();
        $("#userEmail").setValue("Melnikov@mail.ru");
        $("#userNumber").setValue("9607103039");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__year-select").click();
        $(byText("1990")).click();
        $(".react-datepicker__month-select").click();
        $(byText("June")).click();
        $(".react-datepicker__day--021").click();
        $("#submit").click(ClickOptions.usingJavaScript());
        $("#lastName").shouldHave(cssValue("border-bottom-color","rgba(220, 53, 69, 1)"));
    }

    @Test
        //Проверка "State and City", не заполняется State если не выбран город
    void unsuccessfulStateTests (){
        open("https://demoqa.com/automation-practice-form");
        $("#firstName").setValue("Aleksandr");
        $("#lastName").setValue("Melnikov");
        $("#gender-radio-1").click();
        $("#userEmail").setValue("Melnikov@mail.ru");
        $("#userNumber").setValue("9607103039");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__year-select").click();
        $(byText("1990")).click();
        $(".react-datepicker__month-select").click();
        $(byText("June")).click();
        $(".react-datepicker__day--021").click();
        $("#state").click();
        $(byText("NCR")).click();
        $("#submit").click(ClickOptions.usingJavaScript());

        $("[class=modal-header]").shouldHave(text("Thanks for submitting the form"));
                $("[class=modal-body]").shouldNotHave(text("NCR"));
         }
}
