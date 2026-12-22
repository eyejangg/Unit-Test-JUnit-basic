# Unit-Test-JUnit-basic

[![Java Unit Tests](https://github.com/eyejangg/Unit-Test-JUnit-basic/actions/workflows/unit-test.yml/badge.svg)](https://github.com/eyejangg/Unit-Test-JUnit-basic/actions/workflows/unit-test.yml)

โปรเจกต์ตัวอย่างสำหรับเรียนรู้การทำ **Unit Test เบื้องต้นด้วย JUnit 5** ในภาษา Java โดยใช้ Maven เป็นตัวจัดการโปรเจกต์

อ้างอิงเนื้อหาจากบทความ [Unit Test เบื้องต้นด้วย JUnit](https://seblog.senpru.com/unit-test-junit)

## เทคโนโลยีที่ใช้

| เครื่องมือ | เวอร์ชัน |
| ---------- | -------- |
| Java (JDK) | 21 |
| Maven | 3.x |
| JUnit Jupiter | 5.10.2 |
| maven-compiler-plugin | 3.13.0 |
| maven-surefire-plugin | 3.5.2 |
| GitHub Actions | JDK 21 (Temurin) |

## โครงสร้างโปรเจกต์

```text
Unit-Test-JUnit-basic/
├── .github/workflows/
│   └── unit-test.yml              # รัน test อัตโนมัติด้วย GitHub Actions
├── pom.xml
└── src/
    ├── main/java/com/example/
    │   ├── Calculator.java        # เครื่องคิดเลข (บวก ลบ คูณ หาร)
    │   └── Rectangle.java         # สี่เหลี่ยมผืนผ้า (พื้นที่ เส้นรอบรูป)
    └── test/java/com/example/
        ├── CalculatorTest.java    # Test ของ Calculator
        └── RectangleTest.java     # Test ของ Rectangle
```

## สิ่งที่ต้องมี

- JDK 21 ขึ้นไป
- Apache Maven

ตรวจสอบการติดตั้ง:

```bash
java -version
mvn -version
```

## เริ่มต้นใช้งาน

```bash
git clone https://github.com/eyejangg/Unit-Test-JUnit-basic.git
cd Unit-Test-JUnit-basic
mvn test
```

## วิธีรัน Test

```bash
# รันทุก test
mvn test

# ล้างของเก่าแล้วรันใหม่
mvn clean test

# รันทีละคลาส
mvn test -Dtest=CalculatorTest
mvn test -Dtest=RectangleTest

# รันเฉพาะเมธอด
mvn test -Dtest=CalculatorTest#testAdd
mvn test -Dtest=RectangleTest#areaShouldBeWidthTimesLength

# รันหลายคลาสพร้อมกัน
mvn test -Dtest="CalculatorTest,RectangleTest"
```

> **หมายเหตุสำหรับ PowerShell:** ถ้าคำสั่งมีเครื่องหมาย `#` หรือ `,` ให้ใส่เครื่องหมายคำพูดครอบ เช่น
> `mvn test "-Dtest=RectangleTest#areaShouldBeWidthTimesLength"`

เมื่อผ่านทั้งหมดจะเห็นผลลัพธ์ประมาณนี้ (รวม 24 test = `CalculatorTest` 8 + `RectangleTest` 16):

```text
Tests run: 24, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

รายงานผลการทดสอบอยู่ที่ `target/surefire-reports/`

หากใช้ VS Code และติดตั้ง **Extension Pack for Java** แล้ว สามารถกดปุ่ม ▶ **Run Test** เหนือคลาสหรือเมธอดในไฟล์ Test ได้เลย

## ตัวอย่างในโปรเจกต์

### 1. Calculator

คลาสพื้นฐานสำหรับฝึกเขียน test มีเมธอด `add`, `subtract`, `multiply` และ `divide` (หารด้วย 0 จะ throw `IllegalArgumentException`)

| ID | Method | Input | Expected | ประเภท |
| -- | ------ | ----- | -------- | ------ |
| TC01 | add | 5, 3 | 8 | Normal |
| TC02 | subtract | 5, 3 | 2 | Normal |
| TC03 | multiply | 5, 3 | 15 | Normal |
| TC04 | divide | 10, 2 | 5 | Normal |
| TC05 | divide | 10, 0 | `IllegalArgumentException` | Invalid |
| TC06 | add | 0, 0 | 0 | Edge |
| TC07 | add | -5, 3 | -2 | Negative input |
| TC08 | add | 2, 4 | 6 | Normal |

### 2. Rectangle

คลาสเพิ่มเติมสำหรับคำนวณพื้นที่สี่เหลี่ยมผืนผ้า ใช้ฝึกทดสอบค่าทศนิยม (`double`), `@ParameterizedTest`, `assertAll` และการ validate ข้อมูลด้วย `assertThrows`

| เมธอด | หน้าที่ |
| ----- | ------- |
| `area()` | พื้นที่ = กว้าง × ยาว |
| `perimeter()` | เส้นรอบรูป = 2 × (กว้าง + ยาว) |
| `isSquare()` | ตรวจสอบว่าเป็นสี่เหลี่ยมจัตุรัสหรือไม่ |
| constructor | ถ้ากว้างหรือยาว ≤ 0 จะ throw `IllegalArgumentException` |

#### Production Code

ไฟล์ `src/main/java/com/example/Rectangle.java`

```java
package com.example;

public class Rectangle {

    private final double width;
    private final double length;

    public Rectangle(double width, double length) {
        if (width <= 0 || length <= 0) {
            throw new IllegalArgumentException("ความกว้างและความยาวต้องมากกว่า 0");
        }
        this.width = width;
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public double getLength() {
        return length;
    }

    /** พื้นที่ = กว้าง x ยาว */
    public double area() {
        return width * length;
    }

    /** เส้นรอบรูป = 2 x (กว้าง + ยาว) */
    public double perimeter() {
        return 2 * (width + length);
    }

    /** เป็นสี่เหลี่ยมจัตุรัสหรือไม่ */
    public boolean isSquare() {
        return Double.compare(width, length) == 0;
    }
}
```

#### Test Cases

| ID | Method | Input (กว้าง, ยาว) | Expected | ประเภท |
| -- | ------ | ------------------ | -------- | ------ |
| RC01 | area | 5, 4 | 20.0 | Normal |
| RC02 | area | 2.5, 4.2 | 10.5 | Decimal |
| RC03 | area | 1, 1 / 2, 3 / 10, 10 / 0.5, 4 | 1 / 6 / 100 / 2 | Parameterized (4 ชุด) |
| RC04 | perimeter | 5, 4 | 18.0 | Normal |
| RC05 | isSquare | 5, 5 | true | Normal |
| RC06 | isSquare | 5, 4 | false | Normal |
| RC07 | getWidth / getLength | 3, 7 | 3 และ 7 | Getter |
| RC08 | constructor | กว้าง = 0, -1, -99.5 | `IllegalArgumentException` | Invalid (3 ชุด) |
| RC09 | constructor | ยาว = 0, -1, -99.5 | `IllegalArgumentException` | Invalid (3 ชุด) |

#### Test Code

ไฟล์ `src/test/java/com/example/RectangleTest.java`

```java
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
```

#### รันเฉพาะ RectangleTest

```bash
mvn test -Dtest=RectangleTest
```

ผลที่คาดว่าจะได้ (รวม 16 test = 6 test ปกติ + 4 ชุดจาก `areaWithManyInputs` + 3 ชุดจาก `invalidWidthShouldThrow` + 3 ชุดจาก `invalidLengthShouldThrow`):

```text
Tests run: 16, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## สรุปความรู้ที่ใช้ในโปรเจกต์

### สถาปัตยกรรม JUnit 5

- **JUnit Platform** ประสานการค้นหาและรัน Test Engine
- **JUnit Jupiter** API และ Engine สำหรับเขียน test แบบใหม่ (JUnit 5)
- **JUnit Vintage** Engine สำหรับรันชุดทดสอบ JUnit 3/4 เดิม

### รูปแบบ AAA (Arrange - Act - Assert)

```java
@Test
void testAdd() {
    // Arrange: เตรียมข้อมูลและ object
    Calculator calculator = new Calculator();
    // Act: เรียกใช้งาน
    int result = calculator.add(5, 3);
    // Assert: ตรวจสอบผล
    assertEquals(8, result);
}
```

### Annotations ที่ใช้บ่อย

| Annotation | หน้าที่ |
| ---------- | ------- |
| `@Test` | ระบุว่าเป็น test method |
| `@BeforeEach` | ทำงานก่อนแต่ละ test |
| `@AfterEach` | ทำงานหลังแต่ละ test |
| `@BeforeAll` | ทำงานครั้งเดียวก่อน test ทั้งหมดในคลาส (ต้องเป็น `static`) |
| `@AfterAll` | ทำงานครั้งเดียวหลัง test ทั้งหมดในคลาส (ต้องเป็น `static`) |
| `@DisplayName` | กำหนดชื่อที่แสดงในรายงาน |
| `@Disabled` | ข้าม test |
| `@ParameterizedTest` | รัน test เดียวกับข้อมูลหลายชุด |
| `@RepeatedTest` | รัน test ซ้ำ |
| `@Timeout` | จำกัดเวลาการรัน |

ลำดับการทำงาน: `@BeforeAll` → (`@BeforeEach` → `@Test` → `@AfterEach`) ของแต่ละ test → `@AfterAll`

> อย่าเขียน test ให้พึ่งพาลำดับการรันระหว่างเมธอด

### Assertions ที่ใช้บ่อย

| Assertion | ตรวจสอบ |
| --------- | ------- |
| `assertEquals(expected, actual)` | ค่าเท่ากัน |
| `assertNotEquals(unexpected, actual)` | ค่าไม่เท่ากัน |
| `assertTrue(condition)` / `assertFalse(condition)` | จริง / เท็จ |
| `assertNull(value)` / `assertNotNull(value)` | เป็น / ไม่เป็น null |
| `assertSame(expected, actual)` | reference เดียวกัน |
| `assertArrayEquals(expected, actual)` | array เท่ากัน |
| `assertThrows(Type.class, executable)` | เกิด exception ตามชนิดที่กำหนด |
| `assertDoesNotThrow(executable)` | ไม่เกิด exception |
| `assertAll(...)` | รวมหลาย assertion ไว้ด้วยกัน |

> เมื่อเปรียบเทียบ `double` ให้ใส่ค่า delta เสมอ เช่น `assertEquals(10.5, result, 0.0001)`

### TDD: Red - Green - Refactor

1. **Red** เขียน test สำหรับพฤติกรรมที่ยังไม่มี และดูให้แน่ใจว่าล้มเหลวด้วยเหตุผลที่ถูกต้อง
2. **Green** เขียนโค้ดเท่าที่จำเป็นให้ test ผ่าน
3. **Refactor** ปรับโครงสร้างโค้ดโดยไม่เปลี่ยนพฤติกรรม แล้วรัน test ซ้ำ

### Best Practices

- ตั้งชื่อ test ให้สื่อถึงพฤติกรรมที่ตรวจสอบ
- ใช้รูปแบบ AAA และทดสอบหนึ่งพฤติกรรมหลักต่อหนึ่ง test
- ครอบคลุมทั้ง normal, boundary และ invalid inputs
- หลีกเลี่ยงการพึ่งพาลำดับ เวลา และ external services จริง
- ใช้ test doubles เช่น Mockito เมื่อต้องแยก dependency
- ใช้ JaCoCo วัด coverage แต่ coverage สูงไม่ได้รับประกันว่าโค้ดถูกต้อง
- รัน test ใน CI ทุกครั้งที่ push หรือเปิด pull request

## CI ด้วย GitHub Actions

โปรเจกต์นี้มีไฟล์ `.github/workflows/unit-test.yml` ที่รัน test อัตโนมัติทุกครั้งที่ push หรือเปิด pull request ดูผลได้ที่แท็บ [Actions](https://github.com/eyejangg/Unit-Test-JUnit-basic/actions)

```yaml
name: Java Unit Tests
on: [push, pull_request]
jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v5
      - uses: actions/setup-java@v5
        with:
          distribution: temurin
          java-version: '21'
          cache: maven
      - run: mvn -B test
```

## ประวัติเวอร์ชัน

| เวอร์ชัน | สิ่งที่เปลี่ยนแปลง |
| -------- | ------------------ |
| [v0.0.4](https://github.com/eyejangg/Unit-Test-JUnit-basic/tree/v0.0.4) | อัปเกรด `pom.xml` และ README เป็น Java 21 |
| [v0.0.3](https://github.com/eyejangg/Unit-Test-JUnit-basic/tree/v0.0.3) | เปลี่ยน JDK ใน GitHub Actions จาก 17 เป็น 21 |
| [v.0.0.2](https://github.com/eyejangg/Unit-Test-JUnit-basic/tree/v.0.0.2) | เพิ่ม GitHub Actions สำหรับรัน unit test |
| [v0.0.1](https://github.com/eyejangg/Unit-Test-JUnit-basic/tree/v0.0.1) | เวอร์ชันแรก มี Calculator และ Rectangle พร้อม unit test |

## แบบฝึกหัด

สร้างคลาส `GradeCalculator` ที่คืนเกรดตามคะแนน

| คะแนน | เกรด |
| ----- | ---- |
| 80 - 100 | A |
| 70 - 79 | B |
| 60 - 69 | C |
| 50 - 59 | D |
| 0 - 49 | F |

คะแนนนอกช่วง 0 - 100 ให้ throw `IllegalArgumentException`

ออกแบบ test สำหรับค่า boundary: `0, 49, 50, 59, 60, 69, 70, 79, 80, 100, -1, 101` โดยใช้ `@ParameterizedTest` + `@CsvSource` และ `assertThrows`

## เอกสารอ้างอิง

- [Unit Test เบื้องต้นด้วย JUnit (SE/AI Knowledge Blog)](https://seblog.senpru.com/unit-test-junit)
- [JUnit 5.10.2 User Guide](https://docs.junit.org/5.10.2/user-guide/)
- [Maven Surefire: Using JUnit Platform](https://maven.apache.org/surefire/maven-surefire-plugin/examples/junit-platform.html)
- [JUnit](https://junit.org/)
