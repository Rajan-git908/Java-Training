import java.util.Scanner;

public class Tablel {
    static void Multiply(int num) {
        System.out.println("Multiplication Table of " + num + "is:");
        for (int i = 0; i <= 10; i++) {
            System.out.println(num + "*" + i + "=" + (num * i));
        }

    }

    public static void main(String[] args) {
        Multiply(1);
        Multiply(2);
        Multiply(3);
        Multiply(4);
        Multiply(5);
    }
}
