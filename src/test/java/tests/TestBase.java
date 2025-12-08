package tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;

public class TestBase {

// Bad practice
//    String firstName = "Alex";
//    String lastName = "Egorov";
//    String userEmail = "alex@egorov.com";
//    String userNumber = "1234567890";
//
    @BeforeAll
    static void beforeAll() {
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.browserSize = "1920x1080";
//        Configuration.browser = "chrome";
        Configuration.timeout = 10000;
//        Configuration.holdBrowserOpen = true;
    }

}
