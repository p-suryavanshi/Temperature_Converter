//Created a project to convert temperature From Fahrenheit to Celsius

//Imported Scanner class to takes input from user
import java.util.*;

public class FahrenheitToCelsius {
    static void main(String[] args) {

        //Create object input to use scnner and take input from the user
        Scanner input = new Scanner(System.in);

        //Wlcoming the user by printing these massage
        System.out.println("\n-- Welcome to Temperature Converter --");

        //Takes input of fahrenheit from the user
        System.out.print("\nPlease enter the Temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        //Applyedn Fahrenheit to Celsius Converter formula
        double celsius = (fahrenheit - 32) * 5/9;

        //Printed the output of Celsius
        System.out.println("The Temperature of Fahrenheit in Celsius: " + celsius + "C");

    }
}
