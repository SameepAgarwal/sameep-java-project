package org.project.reportcard.model;

import org.project.common.Identifiable;
import org.project.common.TablePrintable;

import java.util.List;

public record Student(String name, int roll_num, int[] marks, Grade grade) implements TablePrintable, Identifiable<Integer> {
    @Override
    public String printInTableFormatHeader(List<Integer> widths) {
//        String header = String.format("")
//        String marksString = String.format("%d, %d, %d, %d, %d",marks[0],marks[1],marks[2],marks[3],marks[4]);
        String formatter = "| %-" + widths.get(0) + "s | %-" + widths.get(1) + "s | %-" + widths.get(2) + "s | %-" + widths.get(3) + "s |";
        return String.format(formatter, "NAME", "ROLL_NUMBER", "MARKS", "GRADE");
    }

    @Override
    public String printInTableFormatRow(List<Integer> widths) {
        String marksString = String.format("%d, %d, %d, %d, %d",marks[0],marks[1],marks[2],marks[3],marks[4]);
        String formatter = "| %-" + widths.get(0) + "s | %-" + widths.get(1) + "d | %-" + widths.get(2) + "s | %-" + widths.get(3) + "s |";
        return String.format(formatter, name, roll_num, marksString, grade.toString());
    }

    @Override
    public Integer getId() {
        return roll_num;
    }
}
