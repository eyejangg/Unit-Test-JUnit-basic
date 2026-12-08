package com.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class RectangleTest {

    private static final double DELTA = 0.0001;

    @Test
    @DisplayName("คำนวณพื้นที่ได้ถูกต้อง")
    void areaShouldBeWidthTimesLength() {
        Rectangle r = new Rectangle(5, 4);
        assertEquals(20.0, r.area(), DELTA);
    }

    @Test
    @DisplayName("คำนวณพื้นที่ของเลขทศนิยมได้ถูกต้อง")
    void areaWithDecimals() {
        Rectangle r = new Rectangle(2.5, 4.2);
        assertEquals(10.5, r.area(), DELTA);
    }

    @Test
    @DisplayName("คำนวณเส้นรอบรูปได้ถูกต้อง")
    void perimeterShouldBeCorrect() {
        Rectangle r = new Rectangle(5, 4);
        assertEquals(18.0, r.perimeter(), DELTA);
    }

    @ParameterizedTest(name = "กว้าง {0} x ยาว {1} = พื้นที่ {2}")
    @CsvSource({
            "1, 1, 1",
            "2, 3, 6",
            "10, 10, 100",
            "0.5, 4, 2"
    })
    void areaWithManyInputs(double width, double length, double expected) {
        assertEquals(expected, new Rectangle(width, length).area(), DELTA);
    }

    @Test
    @DisplayName("กว้างเท่ากับยาวต้องเป็นสี่เหลี่ยมจัตุรัส")
    void shouldBeSquare() {
        assertTrue(new Rectangle(5, 5).isSquare());
    }

    @Test
    @DisplayName("กว้างไม่เท่ากับยาวต้องไม่ใช่สี่เหลี่ยมจัตุรัส")
    void shouldNotBeSquare() {
        assertFalse(new Rectangle(5, 4).isSquare());
    }

    @Test
    @DisplayName("getter คืนค่าที่ส่งเข้าไปใน constructor")
    void gettersShouldReturnConstructorValues() {
        Rectangle r = new Rectangle(3, 7);
        assertAll(
                () -> assertEquals(3, r.getWidth(), DELTA),
                () -> assertEquals(7, r.getLength(), DELTA)
        );
    }

    @ParameterizedTest(name = "ความกว้าง {0} ต้อง throw exception")
    @ValueSource(doubles = {0, -1, -99.5})
    void invalidWidthShouldThrow(double width) {
        assertThrows(IllegalArgumentException.class, () -> new Rectangle(width, 5));
    }

    @ParameterizedTest(name = "ความยาว {0} ต้อง throw exception")
    @ValueSource(doubles = {0, -1, -99.5})
    void invalidLengthShouldThrow(double length) {
        assertThrows(IllegalArgumentException.class, () -> new Rectangle(5, length));
    }
}