import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;
import java.io.FileNotFoundException;

/*
 * Class: CMSC203 CRN 32324
 * Program: Assignment #1
 * Instructor: Grigoriy A. Grinberg
 * Description: This program reads course grading configuration and student scores,
 * validates inputs, computes a final numeric average and letter grade,
 *and writes a summary report to a file.
 * Due: 02/09/2026
 * Platform/compiler: Eclipse IDE / Oracle JDK
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Olha Sitalenko
 */

public class GradeCalculator {

    public static void main(String[] args) {

        System.out.println("=======================================");
        System.out.println("   CMSC203 Project 1 - Grade Calculator");
        System.out.println("========================================");
        System.out.println();

        //variabless
        String courseName = "CMSC203 Computer Science 1";
        int numCategories = 3;
        String category1Name = "Projects";
        String category2Name = "Quizzes";
        String category3Name = "Exams";
        int category1Weight = 40;
        int category2Weight = 30;
        int category3Weight = 30;
        boolean useDefaultConfig = false;

        System.out.println("Loading configuration from gradeconfig.txt ...");

        try {
            Scanner configScanner = new Scanner(new File("gradeconfig.txt"));

            if (configScanner.hasNextLine())
            {
                courseName = configScanner.nextLine().trim();
            } else 
            {
                useDefaultConfig = true;
            }

            if (!useDefaultConfig) 
            {
                if (configScanner.hasNextInt()) 
                {
                    numCategories = configScanner.nextInt();
                } else {
                    useDefaultConfig = true;
                }
            }

            if (!useDefaultConfig && numCategories != 3) {
                System.out.println("Config has " + numCategories + " categories, but this program"
                		+ " supports 3. Using defaults.");
                useDefaultConfig = true;
            }

            if (!useDefaultConfig) 
            {
                if (configScanner.hasNext()) category1Name = configScanner.next();
                else useDefaultConfig = true;

                if (!useDefaultConfig && configScanner.hasNextInt()) category1Weight = configScanner.nextInt();
                else useDefaultConfig = true;

              if (!useDefaultConfig && configScanner.hasNext()) category2Name = configScanner.next();
                else useDefaultConfig = true;

               if (!useDefaultConfig && configScanner.hasNextInt()) category2Weight = configScanner.nextInt();
                else useDefaultConfig = true;

                if (!useDefaultConfig && configScanner.hasNext()) category3Name = configScanner.next();
                else useDefaultConfig = true;

                if (!useDefaultConfig && configScanner.hasNextInt()) category3Weight = configScanner.nextInt();
                else useDefaultConfig = true;

               if (!useDefaultConfig) {
                    int totalWeight = category1Weight + category2Weight + category3Weight;
                    if (totalWeight != 100) {
                        System.out.println("Error: weights don't add up to 100. Using defaults.");
                        useDefaultConfig = true;
                    }
                }
            }

            configScanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Configuration file not found. Using default configuration.");
            useDefaultConfig = true;
        } catch (Exception e) {
            System.out.println("Error reading configuration. Using default configuration.");
            useDefaultConfig = true;
        }

       
        if (useDefaultConfig) {
            courseName = "CMSC203 Computer Science I";
            numCategories = 3;

            category1Name = "Projects";
            category2Name = "Quizzes";
            category3Name = "Exams";

            category1Weight = 40;
            category2Weight = 30;
            category3Weight = 30;
        } 
        else 
        {
            System.out.println("Configuration loaded successfully.");
        }

        System.out.println();
        System.out.println("Using input file: grades_input.txt");
        System.out.println("Using output file: grades_report.txt");
        System.out.println();
        System.out.println("Reading student scores...");
        System.out.println();

        //variables
        String firstName = "";
        String lastName = "";

        double cat1Average = 0.0;
        double cat2Average = 0.0;
        double cat3Average = 0.0;
//-----
        
        
        try 
        {
            Scanner studentScanner = new Scanner(new File("grades_input.txt"));

            if (studentScanner.hasNextLine()) firstName = studentScanner.nextLine().trim();
            if (studentScanner.hasNextLine()) lastName = studentScanner.nextLine().trim();

            String readCatName = "";
            while (studentScanner.hasNextLine()) {
                readCatName = studentScanner.nextLine().trim();
                if (readCatName.length() > 0) break;
            }

            int count = 0;
            if (studentScanner.hasNextInt()) {
                count = studentScanner.nextInt();
            } 
            else 
            {
                System.out.println("Error: expected number of scores after category " + readCatName);
                studentScanner.close();
                return;
            }

            double sum = 0.0;
            int readScores = 0;
            while (readScores < count && studentScanner.hasNext()) {
                if (studentScanner.hasNextDouble()) {
                    double s = studentScanner.nextDouble();
                    sum += s;
                    readScores++;
                } 
                else
                {        
                    studentScanner.next();
                }
            }

            
            if (studentScanner.hasNextLine()) studentScanner.nextLine();

            double avg = 0.0;
            if (count > 0 && readScores > 0) avg = sum / readScores;

            if (readCatName.equals(category1Name)) cat1Average = avg;
            else if (readCatName.equals(category2Name)) cat2Average = avg;
            else if (readCatName.equals(category3Name)) cat3Average = avg;
            else System.out.println("WARNING: Category '" + readCatName + "' not in config. Skipped/ignored.");

       //----
            readCatName = "";
            while (studentScanner.hasNextLine()) {
                readCatName = studentScanner.nextLine().trim();
                if (readCatName.length() > 0) break;
            }

            count = 0;
            if (studentScanner.hasNextInt()) {
                count = studentScanner.nextInt();
            } else {
                System.out.println("Error: expected number of scores after category " + readCatName);
                studentScanner.close();
                return;
            }

            sum = 0.0;
            readScores = 0;

            while (readScores < count && studentScanner.hasNext()) {
                if (studentScanner.hasNextDouble()) {
                    double s = studentScanner.nextDouble();
                    sum += s;
                    readScores++;
                } 
                else
                {
                    studentScanner.next();
                }
            }

            if (studentScanner.hasNextLine()) studentScanner.nextLine();

            avg = 0.0;
            if (count > 0 && readScores > 0) avg = sum / readScores;

            if (readCatName.equals(category1Name)) cat1Average = avg;
            else if (readCatName.equals(category2Name)) cat2Average = avg;
            else if (readCatName.equals(category3Name)) cat3Average = avg;
            else System.out.println("WARNING: Category '" + readCatName + "' not in config. Skipped/ignored.");

       //--------
            readCatName = "";
            while (studentScanner.hasNextLine()) {
                readCatName = studentScanner.nextLine().trim();
                if (readCatName.length() > 0) break;
            }

            count = 0;
            if (studentScanner.hasNextInt()) {
                count = studentScanner.nextInt();
            } else {
                System.out.println("Error: expected number of scores after category " + readCatName);
                studentScanner.close();
                return;
            }

            sum = 0.0;
            readScores = 0;

            while (readScores < count && studentScanner.hasNext()) {
                if (studentScanner.hasNextDouble()) {
                    double s = studentScanner.nextDouble();
                    sum += s;
                    readScores++;
                } else 
                {
                    studentScanner.next();
                }
            }

            if (studentScanner.hasNextLine()) studentScanner.nextLine();

            avg = 0.0;
            if (count > 0 && readScores > 0) avg = sum / readScores;

            if (readCatName.equals(category1Name)) cat1Average = avg;
            else if (readCatName.equals(category2Name)) cat2Average = avg;
            else if (readCatName.equals(category3Name)) cat3Average = avg;
            else System.out.println("WARNING: Category '" + readCatName + "' not in config. Skipped/ignored.");

            studentScanner.close();

        } catch (FileNotFoundException e) 
        {
            System.out.println("ERROR: grades_input.txt file not found!");
            System.out.println("Program ending.");
            return;
        } catch (Exception e) 
        {
            System.out.println("Error reading student grades file!");
            System.out.println("Program ending.");
            return;
        }

        // summary
        System.out.println("Student: " + firstName + " " + lastName);
        System.out.println("Course: " + courseName);
        System.out.println();

        System.out.println("Category Results:");
        System.out.printf("  %s (%d%%): average = %.2f%n", category1Name, category1Weight, cat1Average);
        System.out.printf("  %s (%d%%): average = %.2f%n", category2Name, category2Weight, cat2Average);
        System.out.printf("  %s (%d%%): average = %.2f%n", category3Name, category3Weight, cat3Average);
        System.out.println();

        // input checking
        Scanner keyboard = new Scanner(System.in);
        String userChoice = "";
        boolean validChoice = false;

        while (!validChoice) {
            System.out.print("Apply +/- grading? (Y/N): ");
            userChoice = keyboard.nextLine().trim();

            if (userChoice.equalsIgnoreCase("Y") || userChoice.equalsIgnoreCase("N")) {
                validChoice = true;
            } 
            else 
            {
                System.out.println("Invalid input. Please enter Y or N.");
            }
        }

        boolean doPlusMinus = userChoice.equalsIgnoreCase("Y");
        System.out.println();

        // calculations
        double finalAverage =
                (cat1Average * category1Weight / 100.0) +
                (cat2Average * category2Weight / 100.0) +
                (cat3Average * category3Weight / 100.0);

        System.out.printf("Overall numeric average: %.2f%n", finalAverage);

        // letters grading 
        String letterGrade;
        if (finalAverage >= 90.0) letterGrade = "A";
        else if (finalAverage >= 80.0) letterGrade = "B";
        else if (finalAverage >= 70.0) letterGrade = "C";
        else if (finalAverage >= 60.0) letterGrade = "D";
        else letterGrade = "F";

        System.out.println("Base letter grade: " + letterGrade);

        String finalLetterGrade = letterGrade;

        if (doPlusMinus && !letterGrade.equals("F")) {
            double decimalPart = finalAverage - (int) finalAverage;
            if (decimalPart >= 0.70) finalLetterGrade = letterGrade + "+";
            else if (decimalPart <= 0.30) finalLetterGrade = letterGrade + "-";
        }

        System.out.println("Final letter grade: " + finalLetterGrade);
        System.out.println();

        // ---------- WRITE REPORT FILE ----------
        try {
            PrintWriter reportWriter = new PrintWriter("grades_report.txt");

            reportWriter.println("=======================================");
            reportWriter.println("   CMSC203 Project 1 - Grade Calculator");
            reportWriter.println("========================================");
            reportWriter.println();
            reportWriter.println("Course: " + courseName);
            reportWriter.println("Student: " + firstName + " " + lastName);
            reportWriter.println();
            reportWriter.println("Category Results:");
            reportWriter.printf("  %s (%d%%): average = %.2f%n", category1Name, category1Weight, cat1Average);
            reportWriter.printf("  %s (%d%%): average = %.2f%n", category2Name, category2Weight, cat2Average);
            reportWriter.printf("  %s (%d%%): average = %.2f%n", category3Name, category3Weight, cat3Average);
            reportWriter.println();
            reportWriter.printf("Overall numeric average: %.2f%n", finalAverage);
            reportWriter.println("Final letter grade: " + finalLetterGrade);
            reportWriter.println();

            if (doPlusMinus) reportWriter.println("+/- grading was applied.");
            else reportWriter.println("+/- grading was not applied.");

            reportWriter.println();
            if (useDefaultConfig) reportWriter.println("Note: Default configuration was used.");
            else reportWriter.println("Configuration loaded from gradeconfig.txt.");

            reportWriter.close();

            System.out.println("Summary written to grades_report.txt");

        } 
        catch (FileNotFoundException e) 
        {
            System.out.println("Error: Could not write to grades_report.txt");
        }

        keyboard.close();
        System.out.println("Program complete. Goodbye!");
    }
}
