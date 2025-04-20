import java.util.Scanner;

public class Main {
    public static void main(String[] args){
 //1
    /*
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int a = scanner.nextInt();
        System.out.println("Enter second number: ");
        int b = scanner.nextInt();

        int sum = a + b;
        int product = a * b;
        int difference = a - b;
        int division = a / b;
        int remainder = a % b;
        System.out.println("Sum: " + sum);
        System.out.println("Product: " + product);
        System.out.println("Difference: " + difference);
        System.out.println("Division: " + division);
        System.out.println("Remainder: " + remainder);
    */
//2
    /*
        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
        }
    */

//3
    /*
        Scanner scanner = new Scanner(System.in);
        int a, b, temp;
        System.out.print("Enter a: ");
        a = scanner.nextInt();
        System.out.print("Enter b: ");
        b = scanner.nextInt();
        temp = a;
        a = b;
        b = temp;
        System.out.println("Now a = " + a + ", b = " + b);
     */

//4
    /*
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter second number: ");
        int b = scanner.nextInt();
        System.out.print("Enter third number: ");
        int c = scanner.nextInt();
        int max = a;
        if (b > max){
            max = b;
        }
        if (c > max){
            max = c;
        }
        System.out.println("The greatest number: " + max);
     */

//5
    /*
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = scanner.nextInt();
        if (num > 0){
            System.out.println("The number is positive ");
        }else if (num < 0){
            System.out.println("The number is negative ");
        }else{
            System.out.println("The number is zero ");
        }
     */

//6
    /*
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter string: ");
        String text = scanner.nextLine();
        String replaced = text.replace('a', 'b');
        System.out.println("Result: " + replaced);
     */

//7
    /*
        int[] numbers = {1, 2, 3, 4, 5};
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
         System.out.println("Sum of array elements: " + sum);
     */

//8
    /*
        int[] numbers = {5, 9, 3, 7, 2};
        int max = numbers[0];
        int secondMax = Integer.MIN_VALUE;

       for (int i = 1; i < numbers.length; i++){
            if (numbers[i] > max){
                secondMax = max;
                max = numbers[i];
            }else if (numbers[i] > secondMax && numbers[i] != max){
                secondMax = numbers[i];
            }
        }
         System.out.println("The second largest number: " + secondMax);
     */











    }
}