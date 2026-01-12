public class MultiDArray {
    public static void main(String[] args) {
        int array[][]={
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        System.out.print(array[0][0]);
        System.out.print(array[0][1]);
        System.out.println(array[0][2]);
        System.out.print(array[1][0]);
        System.out.print(array[1][1]);
        System.out.println(array[1][2]);
        System.out.print(array[2][0]);
        System.out.print(array[2][1]);
        System.out.print(array[2][2]);
        
        System.out.println("\nPrinting using loops:");

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(array[i][j] +"\t");
            }
           System.out.println();
        }
        System.out.println("\nPrinting without loops:");
       System.out.println(array[0][0] +"\t"
            + array[0][1] +"\t"
            + array[0][2]);
            System.out.println(array[1][0] +"\t"
            + array[1][1] +"\t"
            + array[1][2]);
            System.out.println(array[2][0] +"\t"
            + array[2][1] +"\t"
            + array[2][2]); 
    }
     
}
