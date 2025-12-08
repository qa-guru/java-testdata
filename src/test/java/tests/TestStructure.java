package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestStructure {

    void verify2x3is6Test() {
        assertEquals(2 * 3, 6);
    }

    void verify2x3is6_withAAA_Test() {
        // Arrange
        int a = 2;
        int b = 3;
        int expectedResult = 6;
        int actualResult;

        // Act
        actualResult = a * b;

        // Assert
        assertEquals(expectedResult, actualResult);
    }

}
