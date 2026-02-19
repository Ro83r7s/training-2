import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);
        System.out.println("Please enter values a b c to calculate sum, average" +
                " and subtraction:");
        System.out.print("Enter value a: ");
        int a = input.nextInt();
        System.out.print("Enter value b: ");
        int b = input.nextInt();
        System.out.print("Enter value c: ");
        int c = input.nextInt();

        int sumResult = sum(a, b, c);
        double avgResult = avg(a, b, c);
        int subResult = sub(a, b, c);
        double areaResult = area(a, b);



        System.out.println("The sum is: " + sumResult);
        System.out.println("Avg is " + avgResult);
        System.out.println("Subtraction is " + subResult);
        System.out.println("If a is base and b is height then Area is " + areaResult);
        System.out.println();
        System.out.println("a is even: " + isEven(a));
        System.out.println("b is even: " + isEven(b));
        System.out.println("c is even: " + isEven(c));
        System.out.println();
        System.out.println("a is even? " + "answer is " + evenOrOdd(a));
        System.out.println("b is even? " + "answer is " + evenOrOdd(b));
        System.out.println("c is even? " + "answer is " + evenOrOdd(c));


        input.close();
    }
    public static int sum(int a, int b, int c){
        return a + b + c;
    }
    public static double avg(int a, int b, int c){
        int total = sum(a, b, c);
        return total / 3.0;
    }
    public static int sub(int a, int b, int c){
        return a - b - c;
    }
    public static double area(int a, int b){
        return (a * b) / 2.0;
    }
    public static boolean isEven(int number){
        return number % 2 == 0;
    }
    public static String evenOrOdd(int number){
        if(number % 2 == 0){
            return "even";
            }
        else{
            return "odd";
        }
    }
}
