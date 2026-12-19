package org.project.reportcard;

import org.project.common.InputMethods;
import org.project.common.menu.ConsoleMenu;
import org.project.common.repository.FileRepository;
import org.project.reportcard.model.Grade;
import org.project.reportcard.model.Student;
import org.project.reportcard.mapper.StudentCsvMapper;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.IntStream;

public class ReportCardGenerator {
//    List<Student> students = new ArrayList<>();
    private final static Path FILE_PATH = Paths.get("data/report-card.csv");
    StudentCsvMapper studentCsvMapper = new StudentCsvMapper();
    FileRepository<Student, Integer> studentRepository = new FileRepository<Student, Integer>(FILE_PATH, studentCsvMapper);

    private void addStudent(){
        System.out.println("Details of Student " + studentRepository.getAll().size());
        String name = InputMethods.readStringInput("Name");
        //RollNumber Positive and Unique
        int rollNumber = validateAndUpdateRollNumber();
        //5 subject Marks update
        int [] marks = new int[5];
        for (int i = 0; i < 5; i++) {
            marks[i] = InputMethods.readIntInput("Number of Subject " + (i + 1), 0, 100);
        }
        Grade grade = Grade.from(findAverage(marks));
        Student newStudent = new Student(name, rollNumber, marks, grade);
//        System.out.println(newStudent);
        studentRepository.add(newStudent);
    }

    public void startReportCardGenerator(){
        ConsoleMenu menu = new ConsoleMenu("REPORT CARD");
        menu.add("Add Student", this::addStudent)
                .add("Show all report cards", this::showReportCard)
                .add("Search by roll number", () -> printStudentData(searchByRollNumber()))
                .add("Show class topper", ()-> printStudentData(findClassTopper()))
                .add("Show subject Wise Average", ()-> {
                    List<Double> subjectWiseAverage = subjectWiseAverage();
                    if (subjectWiseAverage == null) return;
                    subjectWiseAverage.forEach( value -> System.out.printf(" -> %.2f",value));
                    System.out.println();
                })
                .add("View Students Data", this::printAllStudentsData);
        menu.show();
    }

    public int totalMarks(int[] marks){
        return Arrays.stream(marks).sum();
    }

    public int validateAndUpdateRollNumber(){
        int count = studentRepository.getAll().size();
        do {
            // Ensure positive number
            int rollNumber = InputMethods.readIntInput("Enter Roll Number" , 1, Integer.MAX_VALUE);
            if(studentRepository.getAll().isEmpty()) return rollNumber;
            for (Student student: studentRepository.getAll()){
                if(student.roll_num() == rollNumber){
                    System.out.println("####   Please enter a unique roll number...!  ####");
                    break;
                }
                count--;
                if(count == 0){
                    return rollNumber;
                }
            }
        }while (true);
        // Code Explain via example
        /*
        11, 12, 10 => index = 3
        maanlo 10 dala =>
        1st j=11 => [11==10] x  ==> [3>0 && 11 == 10] x
        2nd j=12 => [12==10] x  ==> [3>0 && 12 == 10] x
        3rd j=10 => [10==10] Yes

        11, 12, 10 => index = 3
        maanlo 9 dala =>
        1st j=11 => [11==9] x  ==> [3>0 && 11 == 10] x
        2nd j=12 => [12==9] x  ==> [3>0 && 12 == 10] x
        3rd j=10 => [10==9] x  ==> [3>0 && 10 == 10] Yes ===> roll number add and return.....!
        */
    }

    public void printStudentData(Student student){
        if(student == null) {
            System.out.println("No Students added yet!");
            return;
        }
        String marksString = String.format("%d, %d, %d, %d, %d",student.marks()[0],student.marks()[1],student.marks()[2],student.marks()[3],student.marks()[4]);
        System.out.printf("Name: %s, Roll Number: %d, Marks: %s%n\n", student.name(), student.roll_num(), marksString);
    }

    public void printAllStudentsData(){
        if (studentRepository.getAll().isEmpty()){
            System.out.println("No Students Added yet!");
        }
        for(Student student: studentRepository.getAll()){
            printStudentData(student);
        }
    }

    public void showReportCard(){
//        String nameMarks;
        System.out.println(InputMethods.printInTableFormat("Report Card", List.of(10, 12, 25, 7), studentRepository.getAll().stream().toList()));
//        for(Student student: students) {
//            System.out.printf("Student %d grade: %s, result: %s" , (students.indexOf(student)+1) ,findGrade(findAverage(student.marks())),findResult(student.marks()));
//        }
        // Roll  Name     Total  %      Grade  Result
//        String line = "+" + "-".repeat(12) + "+" + "-".repeat(22) + "+" + "-".repeat(7) + "+" + "-".repeat(9) + "+" + "-".repeat(7) + "+" + "-".repeat(10) + "+";
//        System.out.println(line);
//        System.out.printf("| %-10s | %-20s | %-5s | %-7s | %-5s | %-8s |%n", "Roll No", "Name", "Total", "Average", "Grade" , "Result");
//        System.out.println(line);
//        //"| %-10d | %-15s | %-5d | %-5.2f | %-3s | %-5s |%n"
//        for (int i = 0; i < numberOfStudents; i++) {
//            // student number i'th
//            int totalMarks = marks[i][0] + marks[i][1] + marks[i][2] + marks[i][3] + marks[i][4];
//            double average = (((double)totalMarks)/500.0)*100;
//            String grade = findGrade(average);
//            String result = findResult(marks[i]);
//            System.out.printf("| %-10d | %-20s | %-5d | %-7.2f | %-5s | %-8s |%n", rollNumbersOfStudents[i], namesOfStudents[i], totalMarks, average, grade, result);
//        }
//        System.out.println(line);
    }

    public Student searchByRollNumber(){
        int rollNumber = InputMethods.readIntInput("Enter roll number wanted to search", 1, Integer.MAX_VALUE);
        return studentRepository.findById(rollNumber);
    }

    public Student findClassTopper(){
        Optional<Student> classTopper = studentRepository.getAll().stream().max(Comparator.comparingInt(s -> Arrays.stream(s.marks()).sum()));
        return classTopper.orElse(null);
    }

    public List<Double> subjectWiseAverage(){
        if(studentRepository.getAll().isEmpty()) {
            System.out.println("No Students are added.");
            return null;
        }
        List<Double> averageMarks = IntStream.range(0,5).mapToDouble(index ->
                studentRepository.getAll().stream().mapToInt(st->
                        st.marks()[index]).average().orElse(0)).boxed().toList();
        return averageMarks;
                //run loop where index from 0 to 4 and
                //get a stream where average of one subject is calculated
    }

    public double findAverage(int [] marks){
        int totalMarks = totalMarks(marks);
        return (((double)totalMarks)/marks.length);
    }


    public String findGrade(double averageMarks){
        if(averageMarks >= 90) return "A+";
        else if(averageMarks < 90 && averageMarks > 80) return "A";
        else if(averageMarks <= 80 && averageMarks > 70) return "B";
        else if(averageMarks <= 70 && averageMarks > 60) return "C";
        else if(averageMarks <= 60 && averageMarks > 50) return "D";
        else return "F";
    }

    public String findResult(int[] marksOfStudent){
        for(int subjectMark : marksOfStudent){
            if(subjectMark < 35) return "FAIL";
        }
        return "PASS";
    }
}

/*
* Flaws in code:
* 1. Grade boundaries are wrong ||
* if (p >= 90) return "A+"; else if (p >= 80) return "A";
*
* 2. Class topper is wrong when every student fails
*
* 3. Infinite loop when input ends
* }catch (NoSuchElementException e){
*     System.out.println("Input is exhausted...");
* }   // ← the loop runs again, fails again, forever
*
*
*
* */