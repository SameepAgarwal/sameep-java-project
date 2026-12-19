package org.project.reportcard.mapper;

import org.project.common.repository.CsvMapper;
import org.project.reportcard.model.Grade;
import org.project.reportcard.model.Student;

public class StudentCsvMapper implements CsvMapper<Student> {
    @Override
    public String header() {
        return "Name,Roll_Number,Marks,Grade";
    }

    @Override
    public String toLine(Student item) {
        String marksString = marksToString(item.marks());
        return String.format("%s,%d,%s,%s", item.name(),item.roll_num(),marksString,item.grade());
    }

    @Override
    public Student fromLine(String Line) {
        String[] parts = Line.split(",");
        String name = parts[0];
        int roll_num = Integer.parseInt(parts[1]);
        int [] marks = new int[]{Integer.parseInt(parts[2]), Integer.parseInt(parts[3]),Integer.parseInt(parts[4]),Integer.parseInt(parts[5]),Integer.parseInt(parts[6])};
        String grade = parts[7];
        return new Student(name, roll_num, marks, Grade.valueOf(grade));
    }

    private String marksToString(int[] marks){
        return String.format("%d,%d,%d,%d,%d",marks[0],marks[1],marks[2],marks[3],marks[4]);
    }
}
