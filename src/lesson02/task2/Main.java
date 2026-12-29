package lesson02.task2;

import java.util.Scanner;

public class Main {
    static void main() {
        IO.println("Enter the student's score: ");
        Scanner scanner = new Scanner(System.in);
        int score = scanner.nextInt();

        if (0 <= score && score <= 29) {
            IO.println("F");
        } else if (30 <= score && score <= 49) {
            IO.println("D");
        } else if (50 <= score && score <= 74) {
            IO.println("C");
        } else if (75 <= score && score <= 89) {
            IO.println("B");
        } else if (90 <= score && score <= 100) {
            IO.println("A");
        } else {
            IO.println("Invalid input");
        }
    }
}