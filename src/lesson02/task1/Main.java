package lesson02.task1;

import java.util.Scanner;

public class Main {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        IO.print("Enter length: ");
        double length = scanner.nextDouble();

        IO.print("Enter width: ");
        double width = scanner.nextDouble();

        if (length <= 0 || width <= 0) {
            IO.println("Error!!! <0");
        } else {
            IO.println("P = " + ((length + width) * 2));
            IO.println("S = " + (length * width));
        }
    }
}