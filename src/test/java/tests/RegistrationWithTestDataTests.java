package tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.appear;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static tests.TestData.*;

public class RegistrationWithTestDataTests {

// Good practice
//    String firstName = "Alex";
//    String lastName = "Egorov";
//    String userEmail = "alex@egorov.com";
//    String userNumber = "1234567890";

//    static String firstName;
//    static String lastName;
//    static String userEmail;
//    static String userNumber;

//    static String firstName,
//            lastName,
//            userEmail,
//            userNumber;
//
//    @BeforeAll
//    static void beforeAll() {
//        firstName = "Alex";
//        lastName = "Egorov";
//        userEmail = "alex@egorov.com";
//        userNumber = "1234567890";
//    }

//    String firstName,
//            lastName,
//            userEmail,
//            userNumber;
//
//    @BeforeEach
//    void beforeAll() {
//        firstName = "Alex";
//        lastName = "Egorov";
//        userEmail = "alex@egorov.com";
//        userNumber = "1234567890";
//    }

    @Test()
    void successfulRegistrationTest() {
// Good practice
//        String firstName = "Alex";
//        String lastName = "Egorov";
//        String userEmail = "alex@egorov.com";
//        String userNumber = "1234567890";

        String submitFormText = "Thanks for submitting the form";

        open("/automation-practice-form");
        $(".practice-form-wrapper").shouldHave(text("Student Registration Form"));
        executeJavaScript("$('#fixedban').remove()");
        executeJavaScript("$('footer').remove()");

        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#userEmail").setValue(userEmail);
        $("#genterWrapper").$(byText("Other")).click();
        $("#userNumber").setValue(userNumber);
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption("July");
        $(".react-datepicker__year-select").selectOption("2008");
        $(".react-datepicker__day--030:not(.react-datepicker__day--outside-month)").click();
        $("#subjectsInput").setValue("Math").pressEnter();
        $("#hobbiesWrapper").$(byText("Sports")).click();
        $("#uploadPicture").uploadFromClasspath("img/1.png");
        $("#currentAddress").setValue("Some address 1");
        $("#state").click();
        $("#stateCity-wrapper").$(byText("NCR")).click();
        $("#city").click();
        $("#stateCity-wrapper").$(byText("Delhi")).click();
        $("#submit").click();

        $(".modal-dialog").should(appear);
        $("#example-modal-sizes-title-lg").shouldHave(text(submitFormText));
        $(".table-responsive").shouldHave(text(firstName), text(lastName),
                text(userEmail), text(userNumber));
    }

    @Test()
    void successfulRegistration1Test() {
        String firstName = "Alex";
        String lastName = "Egorov";
        String userEmail = "alex@egorov.com";
        String userNumber = "1234567890";

        open("/automation-practice-form");
        $(".practice-form-wrapper").shouldHave(text("Student Registration Form"));
        executeJavaScript("$('#fixedban').remove()");
        executeJavaScript("$('footer').remove()");

        $("#firstName").setValue(firstName);

        $(".modal-dialog").should(appear);
        $("#example-modal-sizes-title-lg").shouldHave(text("Thanks for submitting the form"));
        $(".table-responsive").shouldHave(text(firstName), text(lastName),
                text(userEmail), text(userNumber));
    }
}