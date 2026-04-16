package operationsApplication;

import java.util.Scanner;
import operationsLibrary.TemperatureConverter;

public class PerformTemperatureConversion {
    public void start() {
        Scanner input = new Scanner(System.in);
        System.out.println("Temperature Converter");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.print("Select an option (1 or 2): ");
        int choice = input.nextInt();

        if (choice == 1) {
            System.out.print("Enter temperature in Celsius: ");
            double celsius = input.nextDouble();
            System.out.printf("%.2f Celsius = %.2f Fahrenheit\n", 
                celsius, TemperatureConverter.celsiusToFahrenheit(celsius));
        } else {
            System.out.print("Enter temperature in Fahrenheit: ");
            double fahrenheit = input.nextDouble();
            System.out.printf("%.2f Fahrenheit = %.2f Celsius\n", 
                fahrenheit, TemperatureConverter.fahrenheitToCelsius(fahrenheit));
        }
        input.close();
    }
}