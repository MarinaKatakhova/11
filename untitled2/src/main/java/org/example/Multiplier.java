package org.example;
import java.util.Scanner;

public class Multiplier {
    public static int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите первое число: ");
        int a = scanner.nextInt();
        System.out.print("Введите второе число: ");
        int b = scanner.nextInt();
        int result = multiply(a, b);
        System.out.printf("%d * %d = %d%n", a, b, result);
        scanner.close();
    }
}
