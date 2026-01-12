public class Greastest {

    public static void main(String[] args) {
        int num1 = 600;
        int num2 = 52;
        int num3 = 100;

        if (num1 > num2 && num1 > num3) {
            System.out.println(num1 + " is Greastest.");
        } else if (num2 > num1 && num2 > num3) {
            System.out.println(num2 + " is greastest.");
        } else {
            System.out.println(num3 + " is greastest.");
        }

    }
}