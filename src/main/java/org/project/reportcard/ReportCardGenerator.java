package org.project.reportcard;

import org.project.common.InputMethods;

public class ReportCardGenerator {

    public static void startReportCardGenerator(){

        int numberOfStudents = InputMethods.readIntInput("Enter the number of students", 1, 50);
        int dataEntryCount = 0;

        String[] namesOfStudents = new String[numberOfStudents];
        int[] rollNumbersOfStudents = new int[numberOfStudents];
        int[][] marks = new int[numberOfStudents][5];

        while (dataEntryCount < numberOfStudents) {
            ///Name Input
            namesOfStudents[dataEntryCount] = InputMethods.readStringInput("Enter the holderName of student " + (dataEntryCount + 1));
            ///RollNumber Positive and Unique
            validateAndUpdateRollNumber(rollNumbersOfStudents, dataEntryCount);
            ///5 subject Marks update
            for (int i = 0; i < 5; i++) {
                marks[dataEntryCount][i] = InputMethods.readIntInput("Enter number of subject " + (i + 1), 0, 100);
            }
            dataEntryCount++;
        }
        //printStudentsData(numberOfStudents, namesOfStudents, rollNumbersOfStudents, marks);

        do {
            int choice = InputMethods.readIntInput("MENU: \nPress 1: Show all report cards\nPress 2: Search by roll number\nPress 3: Show class topper\nPress 4: Show subject-wise average\nPress 5: View Students Data\nPress 6: Exit\nEnter your Choice", 1, 6);
            switch (choice) {
                case 1:
                    showReportCard(numberOfStudents, namesOfStudents, rollNumbersOfStudents, marks);
                    break;
                case 2:
                    searchByRollNumber(numberOfStudents, namesOfStudents, rollNumbersOfStudents, marks);
                    break;
                case 3:
                    findClassTopper(numberOfStudents, namesOfStudents, rollNumbersOfStudents, marks);
                    break;
                case 4:
                    subjectWiseAverage(numberOfStudents, marks);
                    break;
                case 5:
                    printStudentsData(numberOfStudents, namesOfStudents, rollNumbersOfStudents, marks);
                    break;
                case 6:
                    System.out.println("\nThanks for using our service... EXIT...!");
                    return;
            }
        } while (true);
    }

    public static void validateAndUpdateRollNumber(int [] rollNumbersOfStudents , int index){
        do {
            // Ensure positive number
            int rollNumber = InputMethods.readIntInput("Enter Roll Number" , 1, Integer.MAX_VALUE);

            for (int j : rollNumbersOfStudents){
                if(j == rollNumber){
                    System.out.println("####   Please enter a unique roll number...!  ####");
                    break;
                }
                if(index > 0 && j == rollNumbersOfStudents[index-1]){
                    rollNumbersOfStudents[index] = rollNumber;
                    return;
                }
                else if(index == 0){
                    rollNumbersOfStudents[index] = rollNumber;
                    return;
                }
            }
        }while (true);

        /// Code Explain via example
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

    public static void printStudentData(int index, String [] namesOfStudents, int [] rollNumbersOfStudents, int [][] marks){
        System.out.println("Name: " + namesOfStudents[index] + ", Roll Number: " + rollNumbersOfStudents[index] +
                " Marks in subjects: {" + marks[index][0] + ", " + marks[index][1] + ", " + marks[index][2] + ", " + marks[index][3] + ", " + marks[index][4] + "}");
    }

    public static void printStudentsData(int numberOfStudents, String [] namesOfStudents, int [] rollNumbersOfStudents, int [][] marks){
        for(int i=0 ; i<numberOfStudents ; i++){
            printStudentData(i, namesOfStudents, rollNumbersOfStudents, marks);
            //System.out.println("Name: " + namesOfStudents[i] + ", Roll Number: " + rollNumbersOfStudents[i] + " Marks in subjects: {" + marks[i][0] + ", " + marks[i][1] + ", " + marks[i][2] + ", " + marks[i][3] + ", " + marks[i][4] + "}");
        }
    }

    public static void showReportCard(int numberOfStudents, String[] namesOfStudents , int[] rollNumbersOfStudents, int [][] marks){
        // Roll  Name     Total  %      Grade  Result
        String line = "+" + "-".repeat(12) + "+" + "-".repeat(22) + "+" + "-".repeat(7) + "+" + "-".repeat(9) + "+" + "-".repeat(7) + "+" + "-".repeat(10) + "+";
        System.out.println(line);
        System.out.printf("| %-10s | %-20s | %-5s | %-7s | %-5s | %-8s |%n", "Roll No", "Name", "Total", "Average", "Grade" , "Result");
        System.out.println(line);
        //"| %-10d | %-15s | %-5d | %-5.2f | %-3s | %-5s |%n"
        for (int i = 0; i < numberOfStudents; i++) {
            // student number i'th
            int totalMarks = marks[i][0] + marks[i][1] + marks[i][2] + marks[i][3] + marks[i][4];
            double average = (((double)totalMarks)/500.0)*100;
            String grade = findGrade(average);
            String result = findResult(marks[i]);
            System.out.printf("| %-10d | %-20s | %-5d | %-7.2f | %-5s | %-8s |%n", rollNumbersOfStudents[i], namesOfStudents[i], totalMarks, average, grade, result);
        }
        System.out.println(line);
    }

    public static void searchByRollNumber(int numberOfStudents, String[] namesOfStudents , int[] rollNumbersOfStudents, int [][] marks){
        int rollNumber = InputMethods.readIntInput("Enter roll number wanted to search", 1, Integer.MAX_VALUE);

        for(int i = 0 ; i<numberOfStudents ; i++){
            if(rollNumbersOfStudents[i] == rollNumber){
                System.out.println("Name: " + namesOfStudents[i] + ", Roll Number: " + rollNumber + ", Marks: {" +
                        marks[i][0] + ", " + marks[i][1] + ", " + marks[i][2] + ", " + marks[i][3] + ", " + marks[i][4] + "}");
                return;
            }
        }
        System.out.println("No Student found with provided roll number...!");
    }

    public static void findClassTopper(int numberOfStudents, String[] namesOfStudents , int[] rollNumbersOfStudents, int [][] marks){
        int index = 0;
        int maximumNumber = 0;
        for(int i=0 ; i<numberOfStudents ; i++){
            int totalMarks = marks[i][0] + marks[i][1] + marks[i][2] + marks[i][3] + marks[i][4];
            double average = ((double)totalMarks/500.0)*100;
            if(findResult(marks[i]).equals("PASS")){
                if(maximumNumber < totalMarks){
                    maximumNumber = totalMarks;
                    index = i;
                }
            }
        }
        printStudentData(index, namesOfStudents, rollNumbersOfStudents, marks);
    }

    public static void subjectWiseAverage(int numberOfStudents, int [][] marks){
        double [] subjectWiseAverage = new double[5];
        for(int subject=0 ; subject<5 ; subject++){
            int totalMarks = 0;
            for(int student=0 ; student<numberOfStudents ; student++){
                totalMarks += marks[student][subject];
            }
            double subjectAverage = ((double)totalMarks)/numberOfStudents;
            subjectWiseAverage[subject] = subjectAverage;
        }
        for (int subject = 0 ; subject<5 ; subject++){
            System.out.printf("Subject %d Average: %.2f" ,(subject+1), subjectWiseAverage[subject]);
            if(subject != 4) System.out.print(", ");
            else System.out.print("\n");
        }
    }

    public static String findGrade(double averageMarks){
        if(averageMarks >= 90) return "A+";
        else if(averageMarks < 90 && averageMarks > 80) return "A";
        else if(averageMarks <= 80 && averageMarks > 70) return "B";
        else if(averageMarks <= 70 && averageMarks > 60) return "C";
        else if(averageMarks <= 60 && averageMarks > 50) return "D";
        else return "F";
    }

    public static String findResult(int[] marksOfStudent){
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