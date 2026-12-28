import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.commands.Press;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;



public class RegistryFormTest extends TestBase{

    @Test
    void successfullRegistryFormTest(){
        open("https://demoqa.com/automation-practice-form");
        $("#firstName").setValue("Aleksandr");
        $("#lastName").setValue("Melnikov");
        $("#userEmail").setValue("Melnikov@mail.ru");
        $("#gender-radio-1").click();
        $("#hobbies-checkbox-1").click();
        $("#state").click();
        $(byText("NCR")).click();
        $("#city").click();
        $(byText("Delhi")).click();
        $("#userNumber").setValue("9607103030");
        $("#subjectsInput").setValue("a");
        $(byText("Arts")).click();
        $("#subjectsInput").setValue("m");
        $(byText("Maths")).click();
        $("#currentAddress").setValue("г. Тверь, ул. Ленина, д.1");
        $("#dateOfBirthInput").click();
        $(".react-datepicker__year-select").click();
        $(byText("1990")).click();
        $(".react-datepicker__month-select").click();
        $(byText("June")).click();
        $(".react-datepicker__day--021").click();
        $("#uploadPicture").uploadFromClasspath("TestFile.txt");
        $("#submit").click();

        $("[class=modal-header]").shouldHave(text("Thanks for submitting the form"));
        $("[class=modal-body]").shouldHave(text("Aleksandr Melnikov"),
                        text("Melnikov@mail.ru"),
                text("Male"),
                text("9607103030"),
                text("21 June,1990"),
                text("Arts, Maths"),
                text("Sports"),
                text("TestFile.txt"),
                text("г. Тверь, ул. Ленина, д.1"),
                text("NCR Delhi"));

$("#closeLargeModal").click();
       $("Body").pressEscape();

    }

}
