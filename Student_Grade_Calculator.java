import java.util.Scanner;
public class Student_Grade_Calculator {
    static double getAverage(double grade1, double grade2, double grade3){
        double average = (grade1 + grade2 + grade3) /3;
        return average;
    }
    static void checkRemarks(double average){
        if (average >= 75){
            System.out.print("Passed");
        }
        else{
            System.out.print("Failed");
        }
    }
    
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter grades:");
        double grade1 = input.nextDouble();
        double grade2 = input.nextDouble();
        double grade3 = input.nextDouble();
        double average = getAverage(grade1, grade2, grade3);
        System.out.printf("Average: %.2f\n", average);
        checkRemarks(average);
    }
}
