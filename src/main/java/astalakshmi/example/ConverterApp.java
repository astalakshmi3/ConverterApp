package astalakshmi.example;
import java.util.Scanner;

import static java.lang.String.format;

class ConverterApp {
   // public static Object String;

    public static void  main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- Converter Application---");
            System.out.println("1. Temperature Converter");
            System.out.println("2. Length Converter");
            System.out.println("3. Time Converter");
            System.out.println("4. Exit");
            System.out.println("Enter the number of Converter");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    temperatureConverter(sc);
                    break;
                case 2:
                    lengthConverter(sc);
                    break;
                case 3:
                    timeConverter(sc);
                    break;
                case 4:
                    System.out.println("Bye Bye");
                default:
                    System.out.println("");
            }
        }
        while (choice != 4);
       // sc.close;
    }

    // Temperature Converter
    public static void temperatureConverter(Scanner sc) {
        System.out.println("\n---TemperatureConverter---");
        System.out.println("1. Celsius -> Fahrenheit");
        System.out.println("2. Fahrenheit -> Celsius");
        System.out.println("Choose an Option");
        int option = sc.nextInt();
        System.out.println("Enter Temperature");
        double temp = sc.nextDouble();
        double result = 0;
        String text = "";

        if (option == 1) {
            result = (temp * 9 / 5) + 32;
            text = String.format("%.2f Celsius = %.2f Fahrenheit", temp, result);
        } else if (option == 2) {
            result = (temp - 32) * 5 / 9;
            text = String.format("%.2f Fahrenheit = %.2f Celsius", temp, result);
        } else {
            System.out.println("Invalid Option");
            return;
        }
        System.out.println("Result" + text);
    }
    public static void lengthConverter(Scanner sc)
    {
        System.out.println("\n---Length Converter---");
        System.out.println("1. Meter -> Kilometer");
        System.out.println("2. Kilometer -> Meter");
        System.out.println("Choose Length");
        int option = sc.nextInt();
        System.out.println("Enter the Length");
        double input = sc.nextDouble();
        double result = 0;
        String text = "";
        if (option == 1)
        {
            result = input/100;
            text = String.format("%.2f Meter = %.2f Kilometer",input,result);
        } else if (option == 2)
        {
            result = input * 100;
            text = String.format("%.2f Kilometer -> %.2f Meter",input,result);
        }
        else {
            System.out.println("Invaild Input");
        }
        System.out.println("Result " + text);
    }
        public static void timeConverter(Scanner sc)
        {
            System.out.println("\n---Time Converter---");
            System.out.println("1. Minutes -> Second");
            System.out.println("2. Second -> Minutes");
            System.out.println("Choose an Option");
            int option = sc.nextInt();
            System.out.println("Enter Time");
            double input = sc.nextDouble();
            double result = 0;
            String text = "";
            if (option == 1)
            {
                result = input*60;
                text = String.format("%.2f Minutes -> %.2f Second",input,result);
            } else if (option == 2)
            {
                result = input/60;
                text = String.format("%.2f Second -> %.2f Mintues",input,result);
            }
            else {
                System.out.println("Invalid option");
                return;
            }
            System.out.println("Result" + text);
        }
    }



