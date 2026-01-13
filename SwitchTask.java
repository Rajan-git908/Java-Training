import java.util.Scanner;

public class SwitchTask {

    void Week(){
        System.out.println("Choose the day number from below list:");
        System.out.println("----------------------------------------");
        System.out.println("\t1. Sunday\n\t2. Monday\n\t3. Tuesday\n\t4. Wednesday\n\t5. Thrusday\n\t6. Friday\n\t7. Saturday");

        System.out.println("Enter your choice:");
        Scanner sc=new Scanner(System.in);
        int ch=sc.nextInt();
            switch(ch){
                case 1:
                    System.out.println("Sunday");
                    break;
                case 2:
                    System.out.println("Monday");
                    break;
                case 3:
                    System.out.println("Tuesday");
                    break;
                case 4:
                    System.out.println("Wednesday");
                    break;
                case 5:
                    System.out.println("Thursday");
                    break;
                case 6:
                    System.out.println("Friday");
                    break;
                case 7:
                    System.out.println("Saturday");
                    break;
                default:
                    System.out.println("Invalid choice!....");
            }
    }
    public static void main(String[] args) {
        SwitchTask task=new SwitchTask();
        task.Week();
    }
}
