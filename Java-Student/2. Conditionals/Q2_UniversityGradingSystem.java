import java.util.Scanner;
public class Q2_UniversityGradingSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double grade = 0, score= 0, result = 0;
        int attendance = 12;
        boolean isextracredit = true;

        System.out.print("Enter Score of a student between(0-100): ");
        score = scanner.nextDouble();

        System.out.print("The Score of the student is: " + score + "\n");

        System.out.print("Enter the attendance of the student: ");
        attendance = scanner.nextInt();

        System.out.print("Attendance of the student is: " + attendance + "\n");

        System.out.print("Enter the extra credit of the student(true or false): ");
        isextracredit = scanner.nextBoolean();

        System.out.print("The Extra credit of the student is: " + isextracredit + "\n");
        
        result =(score / 80)*100;
        System.out.println("Result is: " + result);
        grade = (attendance / 12) * 100;
        System.out.println("Grade is: " + grade);

        if (grade >= 90) {
            if(isextracredit)
                grade += 5;
            System.out.println("The Grade of the student is A");
        if (grade >= 80 && isextracredit)
             if(isextracredit)
                grade += 5;
            System.out.println("The Grade of the student is B");
        if (grade >= 70)
             if(isextracredit)
                grade += 5;
            System.out.println("The Grade of the student is C");
        if (grade >= 60) {
             if(isextracredit)
                grade += 5;
            System.out.println("The Grade of the student is D");
        } else {
            System.out.println("The Grade of the student is Fail");
        } 
        





        scanner.close();
    }
}