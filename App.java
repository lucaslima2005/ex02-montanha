//Lucas Lima Silva de Paula
//1261937681

import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Lado A: ");
        int a = scanner.nextInt();

        System.out.print("Lado B: ");
        int b = scanner.nextInt();

        System.out.print("Lado C: ");
        int c = scanner.nextInt();

        if (a == b && b == c) {
            System.out.println("Triângulo Equilátero.");
        } else if (a == b || a == c || b == c) {
            System.out.println("Triângulo Isósceles.");
        } else {
            System.out.println("Triângulo Escaleno.");
        }

        scanner.close();
    }
}