import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("========================================================");
        System.out.println("                    CAMPUSTRACK");
        System.out.println("========================================================");
        System.out.println("       Student Academic Management System");
        System.out.println("--------------------------------------------------------");

        int anotherChoice;

        do {
            // ---------------- STUDENT PROFILE ----------------
            System.out.print("Enter student ID: ");
            String studentId = sc.next();
            sc.nextLine(); // consume pending newline

            System.out.print("Enter full name: ");
            String fullName = sc.nextLine();

            System.out.print("Enter age: ");
            int age = sc.nextInt();
            while (age < 15 || age > 35) {
                System.out.println("Invalid age. Enter a value between 15 and 35.");
                System.out.print("Enter age: ");
                age = sc.nextInt();
            }
            System.out.println("Age accepted.");

            System.out.print("Enter email: ");
            String email = sc.next();

            System.out.println();
            System.out.println("Select course:");
            System.out.println("1. BCA");
            System.out.println("2. B.Sc Computer Science");
            System.out.println("3. B.E/B.Tech");
            System.out.println("4. MCA");
            System.out.println("5. Other");
            System.out.println();

            String courseName = "";
            double baseFee = 0;
            boolean validCourse = false;
            int courseChoice;
            do {
                System.out.print("Enter course choice: ");
                courseChoice = sc.nextInt();

                switch (courseChoice) {
                    case 1:
                        courseName = "BCA";
                        baseFee = 35000;
                        validCourse = true;
                        break;
                    case 2:
                        courseName = "B.Sc Computer Science";
                        baseFee = 30000;
                        validCourse = true;
                        break;
                    case 3:
                        courseName = "B.E/B.Tech";
                        baseFee = 50000;
                        validCourse = true;
                        break;
                    case 4:
                        courseName = "MCA";
                        baseFee = 45000;
                        validCourse = true;
                        break;
                    case 5:
                        courseName = "Other";
                        baseFee = 25000;
                        validCourse = true;
                        break;
                    default:
                        System.out.println("Invalid course choice. Select a value from 1 to 5.");
                }
            } while (!validCourse);
            System.out.println("Course selected: " + courseName);

            System.out.print("Enter semester (1-8): ");
            int semester = sc.nextInt();
            while (semester < 1 || semester > 8) {
                System.out.println("Invalid semester. Enter a value between 1 and 8.");
                System.out.print("Enter semester (1-8): ");
                semester = sc.nextInt();
            }

            sc.nextLine(); // consume pending newline
            System.out.print("Enter career goal: ");
            String careerGoal = sc.nextLine();

            // ---------------- SUBJECT MARKS ----------------
            System.out.println();
            System.out.print("Enter Java marks: ");
            int javaMarks = sc.nextInt();
            while (javaMarks < 0 || javaMarks > 100) {
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
                System.out.print("Enter Java marks: ");
                javaMarks = sc.nextInt();
            }
            System.out.println("Java marks accepted.");

            System.out.print("Enter SQL marks: ");
            int sqlMarks = sc.nextInt();
            while (sqlMarks < 0 || sqlMarks > 100) {
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
                System.out.print("Enter SQL marks: ");
                sqlMarks = sc.nextInt();
            }
            System.out.println("SQL marks accepted.");

            System.out.print("Enter Web Technology marks: ");
            int webMarks = sc.nextInt();
            while (webMarks < 0 || webMarks > 100) {
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
                System.out.print("Enter Web Technology marks: ");
                webMarks = sc.nextInt();
            }
            System.out.println("Web Technology marks accepted.");

            System.out.print("Enter Aptitude marks: ");
            int aptitudeMarks = sc.nextInt();
            while (aptitudeMarks < 0 || aptitudeMarks > 100) {
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
                System.out.print("Enter Aptitude marks: ");
                aptitudeMarks = sc.nextInt();
            }
            System.out.println("Aptitude marks accepted.");

            System.out.print("Enter Communication marks: ");
            int commMarks = sc.nextInt();
            while (commMarks < 0 || commMarks > 100) {
                System.out.println("Invalid marks. Enter a value between 0 and 100.");
                System.out.print("Enter Communication marks: ");
                commMarks = sc.nextInt();
            }
            System.out.println("Communication marks accepted.");

            int totalMarks = javaMarks + sqlMarks + webMarks + aptitudeMarks + commMarks;
            double percentage = (double) totalMarks / 5;

            boolean javaPass = javaMarks >= 35;
            boolean sqlPass = sqlMarks >= 35;
            boolean webPass = webMarks >= 35;
            boolean aptitudePass = aptitudeMarks >= 35;
            boolean commPass = commMarks >= 35;

            boolean academicPassed = javaPass && sqlPass && webPass && aptitudePass
                    && commPass && percentage >= 40;
            String academicResult = academicPassed ? "PASSED" : "FAILED";

            String grade;
            if (!academicPassed) {
                grade = "F";
            } else if (percentage >= 85) {
                grade = "A+";
            } else if (percentage >= 75) {
                grade = "A";
            } else if (percentage >= 65) {
                grade = "B";
            } else if (percentage >= 50) {
                grade = "C";
            } else {
                grade = "D";
            }

            // ---------------- ATTENDANCE ----------------
            System.out.println();
            System.out.print("Enter total classes conducted: ");
            int totalClasses = sc.nextInt();
            while (totalClasses < 1 || totalClasses > 300) {
                System.out.println("Invalid value. Total classes must be between 1 and 300.");
                System.out.print("Enter total classes conducted: ");
                totalClasses = sc.nextInt();
            }

            System.out.print("Enter classes attended: ");
            int attendedClasses = sc.nextInt();
            while (attendedClasses < 0 || attendedClasses > totalClasses) {
                System.out.println("Invalid attendance. Attended classes cannot exceed " + totalClasses + ".");
                System.out.print("Enter classes attended: ");
                attendedClasses = sc.nextInt();
            }
            System.out.println("Attendance accepted.");

            double attendancePercentage = ((double) attendedClasses / totalClasses) * 100;
            String attendanceStatus = (attendancePercentage >= 75) ? "REGULAR" : "SHORTAGE";

            // ---------------- ASSIGNMENTS ----------------
            System.out.println();
            System.out.print("How many assignment scores do you want to enter? ");
            int numAssignments = sc.nextInt();
            while (numAssignments < 1 || numAssignments > 10) {
                System.out.println("Invalid value. Enter a number between 1 and 10.");
                System.out.print("How many assignment scores do you want to enter? ");
                numAssignments = sc.nextInt();
            }

            int assignmentTotal = 0;
            int validAssignments = 0;

            System.out.println();
            for (int i = 1; i <= numAssignments; i++) {
                System.out.print("Enter score for assignment " + i + " (0-10, -1 to finish): ");
                int score = sc.nextInt();

                if (score == -1) {
                    System.out.println("Assignment entry completed early.");
                    System.out.println();
                    break;
                }

                if (score < 0 || score > 10) {
                    System.out.println("Invalid score. Assignment " + i + " skipped.");
                    System.out.println();
                    continue;
                }

                System.out.println("Assignment score accepted.");
                System.out.println();
                assignmentTotal += score;
                validAssignments++;
            }

            double assignmentAverage;
            if (validAssignments > 0) {
                assignmentAverage = (double) assignmentTotal / validAssignments;
            } else {
                assignmentAverage = 0.0;
            }

            boolean assignmentPassed = (validAssignments > 0) && (assignmentAverage >= 5);
            String assignmentStatus = assignmentPassed ? "SATISFACTORY" : "NEEDS IMPROVEMENT";

            // ---------------- SCHOLARSHIP ----------------
            int scholarshipPercent;
            if (academicPassed && percentage >= 85 && attendancePercentage >= 85) {
                scholarshipPercent = 10;
            } else if (academicPassed && percentage >= 75 && attendancePercentage >= 75) {
                scholarshipPercent = 5;
            } else {
                scholarshipPercent = 0;
            }
            double scholarshipAmount = baseFee * scholarshipPercent / 100;
            double finalPayableFee = baseFee - scholarshipAmount;

            // ---------------- FEE PAYMENT ----------------
            System.out.printf("Final payable fee: ₹%.2f\n", finalPayableFee);
            System.out.print("Enter amount paid: ");
            double amountPaid = sc.nextDouble();
            while (amountPaid < 0 || amountPaid > finalPayableFee) {
                System.out.println("Invalid amount. Enter a value between 0 and the final payable fee.");
                System.out.print("Enter amount paid: ");
                amountPaid = sc.nextDouble();
            }
            double feeBalance = finalPayableFee - amountPaid;
            String feeStatus = (feeBalance == 0) ? "PAID" : "PENDING";

            // ---------------- FINAL CLEARANCE ----------------
            boolean cleared = academicPassed && (attendancePercentage >= 75)
                    && assignmentPassed && (feeBalance == 0);
            String clearanceStatus = cleared ? "CLEARED FOR NEXT SEMESTER" : "ACTION REQUIRED";

            // ---------------- REPORT ----------------
            System.out.println();
            System.out.println("========================================================");
            System.out.println("                 STUDENT SEMESTER REPORT");
            System.out.println("========================================================");
            System.out.println("Student ID: " + studentId);
            System.out.println("Student Name: " + fullName);
            System.out.println("Age: " + age);
            System.out.println("Email: " + email);
            System.out.println("Course: " + courseName);
            System.out.println("Semester: " + semester);
            System.out.println("Career Goal: " + careerGoal);

            System.out.println();
            System.out.println("---------------- ACADEMIC SUMMARY --------------------");
            System.out.println("Java Marks: " + javaMarks);
            System.out.println("SQL Marks: " + sqlMarks);
            System.out.println("Web Technology Marks: " + webMarks);
            System.out.println("Aptitude Marks: " + aptitudeMarks);
            System.out.println("Communication Marks: " + commMarks);
            System.out.println("Total Marks: " + totalMarks + "/500");
            System.out.printf("Percentage: %.2f%%\n", percentage);
            System.out.println("Academic Result: " + academicResult);
            System.out.println("Grade: " + grade);

            System.out.println();
            System.out.println("---------------- ATTENDANCE SUMMARY ------------------");
            System.out.println("Classes Conducted: " + totalClasses);
            System.out.println("Classes Attended: " + attendedClasses);
            System.out.printf("Attendance Percentage: %.2f%%\n", attendancePercentage);
            System.out.println("Attendance Status: " + attendanceStatus);

            System.out.println();
            System.out.println("---------------- ASSIGNMENT SUMMARY ------------------");
            System.out.println("Valid Assignments: " + validAssignments);
            System.out.println("Assignment Total: " + assignmentTotal);
            System.out.printf("Assignment Average: %.2f\n", assignmentAverage);
            System.out.println("Assignment Status: " + assignmentStatus);

            System.out.println();
            System.out.println("---------------- FEE SUMMARY -------------------------");
            System.out.printf("Base Semester Fee: ₹%.2f\n", baseFee);
            System.out.println("Scholarship Percentage: " + scholarshipPercent + "%");
            System.out.printf("Scholarship Amount: ₹%.2f\n", scholarshipAmount);
            System.out.printf("Final Payable Fee: ₹%.2f\n", finalPayableFee);
            System.out.printf("Amount Paid: ₹%.2f\n", amountPaid);
            System.out.printf("Fee Balance: ₹%.2f\n", feeBalance);
            System.out.println("Fee Status: " + feeStatus);

            System.out.println();
            System.out.println("---------------- FINAL STATUS ------------------------");
            System.out.println("Semester Clearance: " + clearanceStatus);

            System.out.println();
            System.out.println("---------------- FAILED CONDITIONS -------------------");
            boolean anyFailed = false;
            if (!javaPass) {
                System.out.println("- Java marks are below 35.");
                anyFailed = true;
            }
            if (!sqlPass) {
                System.out.println("- SQL marks are below 35.");
                anyFailed = true;
            }
            if (!webPass) {
                System.out.println("- Web Technology marks are below 35.");
                anyFailed = true;
            }
            if (!aptitudePass) {
                System.out.println("- Aptitude marks are below 35.");
                anyFailed = true;
            }
            if (!commPass) {
                System.out.println("- Communication marks are below 35.");
                anyFailed = true;
            }
            if (percentage < 40) {
                System.out.println("- Overall percentage is below 40%.");
                anyFailed = true;
            }
            if (attendancePercentage < 75) {
                System.out.println("- Attendance is below 75%.");
                anyFailed = true;
            }
            if (validAssignments > 0 && assignmentAverage < 5) {
                System.out.println("- Assignment average is below 5.00.");
                anyFailed = true;
            }
            if (validAssignments == 0) {
                System.out.println("- No valid assignment score was entered.");
                anyFailed = true;
            }
            if (feeBalance != 0) {
                System.out.println("- Semester fee is pending.");
                anyFailed = true;
            }
            if (!anyFailed) {
                System.out.println("None");
            }

            System.out.println();
            System.out.println("---------------- RECOMMENDATIONS ---------------------");
            if (!javaPass || !sqlPass || !webPass || !aptitudePass || !commPass) {
                System.out.println("Revisit the failed subject and complete additional practice.");
            }
            if (percentage < 40) {
                System.out.println("Improve overall academic performance.");
            }
            if (attendancePercentage < 75) {
                System.out.println("Attend classes regularly and clear the attendance shortage.");
            }
            if (!assignmentPassed) {
                System.out.println("Complete assignments consistently and maintain an average of at least 5.00.");
            }
            if (feeBalance != 0) {
                System.out.println("Pay the pending semester fee before clearance.");
            }
            if (cleared) {
                System.out.println("Maintain the current performance in the next semester.");
            }
            System.out.println("========================================================");

            // ---------------- PROCESS ANOTHER STUDENT ----------------
            System.out.println();
            System.out.println("Do you want to process another student?");
            System.out.println("1. Yes");
            System.out.println("0. No");
            System.out.print("Enter choice: ");
            anotherChoice = sc.nextInt();
            while (anotherChoice != 0 && anotherChoice != 1) {
                System.out.println("Invalid choice. Enter 1 or 0.");
                System.out.print("Enter choice: ");
                anotherChoice = sc.nextInt();
            }
            System.out.println();

        } while (anotherChoice == 1);

        System.out.println("Thank you for using CampusTrack.");
        sc.close();
    }
}
