import java.util.Scanner;
public class Number_Analyzer {
    static void oddEven(int number){
        if (number / 2 == 0){
            System.out.println("Number is Even");
        }
        else{
            System.out.println("Number is Odd");
        }
    }    
    static void zeroPosNeg(int number){
        if (number == 0){
            System.out.println("Number is Zero");
        }
        else if (number > 0){
            System.out.println("Number is Positive");
        }
        else{
            System.out.println("Number is Negative");
        }
    }
    static int numSquared(int number){
        int squared = (number * number);
        return squared;
    }
    static int numCubed(int number){
        int cubed = (number * number *number);
        return cubed;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        oddEven(number);
        zeroPosNeg(number);
        System.out.println(numSquared(number));
        System.out.println(numCubed(number));
    }
}
