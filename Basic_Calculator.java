import java.util.Scanner;
public class Basic_Calculator{
    static double add(double one, double two){
        return (one + two);
    }
    static double subtract(double one, double two){
        return (one - two);
    }
    static double multiply(double one, double two){
        return (one * two);
    }
    static double divide(double one, double two){
        return (one / two);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("====== Basic Calculator =====");
        System.out.print("Enter First number: ");
        double one = input.nextDouble();
        System.out.println();
        System.out.print("Enter Second number: ");
        double two = input.nextDouble();
        input.close();
        System.out.println("Results of the two numbers:");
        double addition = add(one, two);
        double subtraction = subtract(one, two);
        double multiplication =multiply(one, two);
        double division = divide(one, two);
        System.out.printf("Add %.2f\n", addition);
        System.out.printf("Subtract %.2f\n", subtraction);
        System.out.printf("Muliply %.2f\n", multiplication);
        System.out.printf("Divide %.2f\n", division);
    }
}
