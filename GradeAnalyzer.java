import java.util.Scanner;

public class GradeAnalyzer {

    public static void main(String[] args) {
        GradeAnalyzer grade=new GradeAnalyzer();
        System.out.print("Enter the no.of student: ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String[] name=new String[n];
        int[] mark=new int[n];
        for(int i=1;i<=n;i++){
            System.out.print("Enter the Name Of Student:");
            Scanner na=new Scanner(System.in);
            name[i]=na.nextLine();
            System.out.print("Enter the Marks:");
            Scanner ma=new Scanner(System.in);
            mark[i]=ma.nextInt();
        }
        
    

    }
}
