import java.util.Scanner;

public class Main {

    // these 3 methods are just for design so skip them
    public static void tags(int number) {
        for (int i = 0; i < number; i++) {
            System.out.print("\t");
        }
    } // just to add spaces

    public static void prntDashes() {
        System.out.println("<======================================>");
    }

    public static void solutionScreen(int solutionNumber) {
        prntDashes();
        tags(4);
        System.out.println("Solution " + solutionNumber);
        prntDashes();
    }


    // Question 1 Method
    public static int[] threeInputsArray() {
        Scanner input = new Scanner(System.in);

        int[] array = new int[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Input element number " + (i+1) +": "); // to start from 1
            array[i] = input.nextInt();
        }

        return array;
    }

    // Question 1 Method
    public static int smallestAmong3(int[] array) {

        if ((array[0] <= array[1]) && (array[0] <= array[2]) ) {
            return array[0];
        } else if ((array[1] <= array[0]) && (array[1] <= array[2])) {
            return array[1];
        } else {
            return array[2];
        }
    }


    // Question 2 Method
    public static int inputAnInteger() {
        System.out.print("Enter an element: ");
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        return number;
    }

    // Question 2 Method
    public static String checkSign(int number) {
        if (number > 0) {
            return "positive";
        } else if (number < 0) {
            return "negative";
        } else {
            return "zero";
        }
    }


    // Question 3 Method
    public static String showPassword(){
        Scanner input = new Scanner(System.in);

        System.out.println("1. A password must have at least ten characters." +
                "\n2. A password consists of only letters and digits." +
                "\n3. A password must contain at least two digits.");

        System.out.print("Input a password (You agreeing to the above Terms and Conditions): ");
        String password = input.nextLine();

        return password;
    }

    // Question 3 Method
    public static boolean passwordValid(String password) {

        int digitCounter = 0;

        if (password.length() >= 10) {
            for (int i = 0; i < password.length(); i++) {

                if (Character.isDigit(password.charAt(i))) {
                    digitCounter++;
                }

                if (!Character.isLetterOrDigit(password.charAt(i))) {
                    return false;
                }
            }

            return (digitCounter >= 2);

        } else {
            return false;
        }
    }

    // Question 3 Method
    public static void passwordValid(String showPassword, boolean password) {
        if (password) {
            System.out.println("Password is valid: " + showPassword);
        } else {
            System.out.println("Password is not valid: " + showPassword);
        }
    }


    // Solution 1
    public static void startQ1() {
        solutionScreen(1);
        System.out.println("The smallest value is: " + smallestAmong3(threeInputsArray()));

    }

    // Solution 2
    public static void startQ2() {
        solutionScreen(2);
        System.out.println("The sign for the number you entered is: " + checkSign(inputAnInteger()));

    }

    // Solution 3
    public static void startQ3() {
        solutionScreen(3);

        String myPass = showPassword();

        passwordValid(myPass, passwordValid(myPass));

    }

    public static void main(String[] args) {

        System.out.println();

        startQ1();

        startQ2();

        startQ3();

    }
}
