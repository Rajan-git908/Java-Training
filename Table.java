import java.util.Scanner;

public class Table {
 void Multiply(int num) {
  System.out.println("Multiplication Table of " + num + " is:");
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
 }
    public static void main(String[] args) {
        Table table = new Table();
        table.Multiply(1);
        table.Multiply(2);
        table.Multiply(3);
        table.Multiply(4);
        table.Multiply(5);
    
    }
}
