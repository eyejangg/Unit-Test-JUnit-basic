# Unit-Test-JUnit-basic

โปรเจกต์ตัวอย่างสำหรับเรียนรู้การทำ **Unit Test เบื้องต้นด้วย JUnit 5** ในภาษา Java โดยใช้ Maven เป็นตัวจัดการโปรเจกต์

อ้างอิงเนื้อหาจากบทความ [Unit Test เบื้องต้นด้วย JUnit](https://seblog.senpru.com/unit-test-junit)

## เทคโนโลยีที่ใช้

| เครื่องมือ | เวอร์ชัน |
| ---------- | -------- |
| Java (JDK) | 17 |
| Maven | 3.x |
| JUnit Jupiter | 5.10.2 |
| maven-compiler-plugin | 3.13.0 |
| maven-surefire-plugin | 3.5.2 |

## โครงสร้างโปรเจกต์

```text
junit-demo/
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

- JDK 17 ขึ้นไป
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

เมื่อผ่านทั้งหมดจะเห็นผลลัพธ์ประมาณนี้:

```text
Tests run: ..., Failures: 0, Errors: 0, Skipped: 0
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

คลาสเพิ่มเติมสำหรับฝึกทดสอบค่าทศนิยม (`double`) และ validation

| เมธอด | หน้าที่ |
| ----- | ------- |
| `area()` | พื้นที่ = กว้าง × ยาว |
| `perimeter()` | เส้นรอบรูป = 2 × (กว้าง + ยาว) |
| `isSquare()` | ตรวจสอบว่าเป็นสี่เหลี่ยมจัตุรัสหรือไม่ |
| constructor | ถ้ากว้างหรือยาว ≤ 0 จะ throw `IllegalArgumentException` |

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

## CI ด้วย GitHub Actions (ตัวเลือกเสริม)

สร้างไฟล์ `.github/workflows/unit-test.yml` เพื่อให้รัน test อัตโนมัติทุกครั้งที่ push หรือ pull request

```yaml
name: Java Unit Tests
on: [push, pull_request]
jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: '17'
          cache: maven
      - run: mvn -B test
```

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
