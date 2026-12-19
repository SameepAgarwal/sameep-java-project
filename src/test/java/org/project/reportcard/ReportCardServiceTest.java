package org.project.reportcard;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class ReportCardServiceTest {
    private ReportCardGenerator reportCardGenerator;

    @BeforeEach
    void setUp(){
        reportCardGenerator = new ReportCardGenerator();
    }

    // ---------- total ----------
    @Test
    @DisplayName("Total adds all 5 subjects")
    void totalOfFiveSubjects() {
        int[] marks = {80, 70, 90, 60, 100};
        assertEquals(400, reportCardGenerator.totalMarks(marks));
    }

    @Test
    void totalOfAllZeros() {
        assertEquals(0, reportCardGenerator.totalMarks(new int[]{0, 0, 0, 0, 0}));
    }

    // ---------- percentage ----------
    @Test
    @DisplayName("Percentage keeps decimals (no integer division)")
    void percentageKeepsDecimals() {
        assertEquals(90.2, reportCardGenerator.findAverage(new int[]{100, 81, 90, 80, 100}), 0.001);
    }

    // ---------- grade: boundaries are where bugs hide ----------
    @ParameterizedTest(name = "{0}% gives grade {1}")
    @CsvSource({
            "100, A+",
            "90,  A+",
            "89.99, A",
            "80.01, A",
            "80,  B",
            "70.01,  B",
            "70,  C",
            "60.01,  C",
            "60,  D",
            "50.01,  D",
            "50, F",
            "0,   F"
    })
    void gradeBoundaries(double percentage, String expectedGrade) {
        assertEquals(expectedGrade, reportCardGenerator.findGrade(percentage));
    }

    // ---------- fail rule ----------
    @Test
    @DisplayName("Fails if any one subject is below 35, even with a high total")
    void failsWithOneLowSubject() {
        int[] marks = {100, 100, 100, 100, 34};
        assertEquals("FAIL", reportCardGenerator.findResult(marks));
    }

    @Test
    void passesWhenLowestIsExactly35() {
        int[] marks = {35, 35, 35, 35, 35};
        assertEquals("PASS", reportCardGenerator.findResult(marks));
    }

    // ---------- validation ----------
//    @ParameterizedTest
//    @ValueSource(ints = {-1, 101, 500})
//    void invalidMarksThrow(int mark) {
//        assertThrows(IllegalArgumentException.class, () -> reportCardGenerator.validateMarks(mark));
//    }

//    @ParameterizedTest
//    @ValueSource(ints = {0, 35, 100})
//    void validMarksDoNotThrow(int mark) {
//        assertDoesNotThrow(() -> reportCardGenerator.validateMarks(mark));
//    }
}
