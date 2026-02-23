package assignment1;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

public class StudentGradeParameterizedTest {

    // 1️ Use @ValueSource → valid positive marks
    @ParameterizedTest
    @ValueSource(ints = {10, 40, 75, 100})
    void testValidMarks(int marks) {
        StudentGradeCalculator calc = new StudentGradeCalculator();
        assertDoesNotThrow(() -> calc.addMarks(marks));
    }

    // 2️ Use @CsvSource → multiple sets of marks and expected averages
    @ParameterizedTest
    @CsvSource({
        "50,50,50",
        "40,60,50",
        "80,100,90"
    })
    void testAverage(int m1, int m2, double expectedAvg) {
        StudentGradeCalculator calc = new StudentGradeCalculator();
        calc.addMarks(m1);
        calc.addMarks(m2);

        assertEquals(expectedAvg, calc.calculateAverage());
    }

    // 3️ Use @CsvSource → PASS / FAIL scenarios
    @ParameterizedTest
    @CsvSource({
        "50,50,PASS",
        "30,30,FAIL",
        "40,40,PASS"
    })
    void testResult(int m1, int m2, String expectedResult) {
        StudentGradeCalculator calc = new StudentGradeCalculator();
        calc.addMarks(m1);
        calc.addMarks(m2);

        assertEquals(expectedResult, calc.getResult());
    }

    // 4️ Use @ValueSource → negative marks exception
    @ParameterizedTest
    @ValueSource(ints = {-1, -10, -100})
    void testNegativeMarks(int marks) {
        StudentGradeCalculator calc = new StudentGradeCalculator();
        assertThrows(IllegalArgumentException.class,
                () -> calc.addMarks(marks));
    }

    // 5️ Use @MethodSource → complex multiple marks
    @ParameterizedTest
    @MethodSource("provideMarksForAverage")
    void testMultipleMarksAverage(int[] marks, double expectedAvg) {
        StudentGradeCalculator calc = new StudentGradeCalculator();

        for (int m : marks) {
            calc.addMarks(m);
        }

        assertEquals(expectedAvg, calc.calculateAverage());
    }

    static Stream<Arguments> provideMarksForAverage() {
        return Stream.of(
                Arguments.of(new int[]{50, 60, 70}, 60),
                Arguments.of(new int[]{40, 40, 40, 40}, 40),
                Arguments.of(new int[]{90, 80}, 85)
        );
    }

    // 6️ No marks exception
    @ParameterizedTest
    @ValueSource(ints = {1})  // dummy trigger
    void testNoMarksException(int dummy) {
        StudentGradeCalculator calc = new StudentGradeCalculator();
        assertThrows(IllegalStateException.class,
                calc::calculateAverage);
    }
}
