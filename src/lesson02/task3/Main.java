package lesson02.task3;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        IO.print("Enter N: ");
        int N = scanner.nextInt();

        for (int i = 1; i <= 10; i++) {
            IO.println(N + " * " + i + " = " + N * i);
        }
    }
}
