import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class RegistryFormTest extends TestBase{

    @Test
    void successfullRegistryFormTest(){
        open("/automation-practice-form");
        $("#firstName").setValue("Aleksandr");
        $("#lastName").setValue("Melnikov");
        $("#userEmail").setValue("Melnikov@mail.ru");
        $("#genterWrapper").$(byText("Male")).click();
        $("#hobbiesWrapper").$(byText("Sports")).click();
        $("#hobbiesWrapper").$(byText("Music")).click();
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
        $(".react-datepicker__year-select").selectOption("1990");
        $(".react-datepicker__month-select").selectOption("June");
        $(".react-datepicker__day--021").click();
        $("#uploadPicture").uploadFromClasspath("image.png");
        $("#submit").click();

        $(".modal-header").shouldHave(text("Thanks for submitting the form"));
        $(".modal-body").shouldHave(text("Aleksandr Melnikov"));
        $(".modal-body").shouldHave(text("Male"));
        $(".modal-body").shouldHave(text("9607103030"));
        $(".modal-body").shouldHave(text("21 June,1990"));
        $(".modal-body").shouldHave(text("Arts, Maths"));
        $(".modal-body").shouldHave(text("Sports, Music"));
        $(".modal-body").shouldHave(text("image.png"));
        $(".modal-body").shouldHave(text("г. Тверь, ул. Ленина, д.1"));
        $(".modal-body").shouldHave(text("NCR Delhi"));


$("#closeLargeModal").click();
       $("Body").pressEscape();
    }
}
