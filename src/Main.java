import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        double num1 = sc.nextDouble();
        System.out.println("Enter the second number: ");
        double num2 = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter the operator");
        char operator = sc.next().charAt(0);
        boolean validation = true;
        double result = 0;
        switch (operator){
            case '+'-> System.out.println(result=num1 + num2);
            case '-'-> System.out.println(result=num1 - num2);
            case '*'-> System.out.println(result=num1 * num2);
            case '/'-> {
                if (num2 == 0) {
                    System.out.println("Division by zero");
                    validation = false;
                }
                result = num1 / num2;
            }
            case '%'-> System.out.println(result=num1 % num2);

        }
        if (validation)
            System.out.println(result);
    }
}