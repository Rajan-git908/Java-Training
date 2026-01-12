public class MDArray {
    public static void main(String[] args) {
        String[][] Students= {
            {"Rajan", "9819877891", "thakurrajan795@gmail.com", "Mahottari", "BIT"},
            {"Ashish", "9819877892", "ashish@gmail.com", "Rangeli", "BIT"},
            {"Hemant", "9819877893", "hemant@gmail.com", "Morang", "BIT"},
            {"Nabin", "9819877894", "nabin@gmail.com", "Morang", "BIT"},
            {"Raju"," 9819877895", "raju@gmail.com", "Morang", "BCA"},
            {"Bibek", "9819877896", "bibek@gmail.com", "Sarlahi", "BIT"},
            {"Sanjay", "9819877897", "sanjay@gmail.com", "Morang", "BCA"},
            {"Anisha", "9819877898", "anisha@gmail.com", "Morang", "BIT"},
            {"Ritesh", "9819877899", "ritesh@gmail.com", "Morang", "BIT"},
            {"Sujan", "9819877800", "sujan@gmail.com", "Morang", "BIT"},

        };

        System.out.println("Student Details:");
        System.out.println("Name\tPhone\tEmail\tAddress\tFaculty");
        System.out.println("---------------------------------------------------------------");
        System.out.println(Students[0][0] + "\t" 
        + Students[0][1] + "\t" 
        + Students[0][2] + "\t" 
        + Students[0][3] + "\t" 
        + Students[0][4]);
        System.out.println(Students[1][0] + "\t"
        + Students[1][1] + "\t"
        + Students[1][2] + "\t"
        + Students[1][3] + "\t"
        + Students[1][4]);
        System.out.println(Students[2][0] + "\t"
        + Students[2][1] + "\t"
        + Students[2][2] + "\t"
        + Students[2][3] + "\t"
        + Students[2][4]);
        System.out.println(Students[3][0] + "\t"
        + Students[3][1] + "\t"
        + Students[3][2] + "\t"
        + Students[3][3] + "\t"
        + Students[3][4]);
        System.out.println(Students[4][0] + "\t"
        + Students[4][1] + "\t"
        + Students[4][2] + "\t"
        + Students[4][3] + "\t"
        + Students[4][4]);
        System.out.println(Students[5][0] + "\t"
        + Students[5][1] + "\t"
        + Students[5][2] + "\t"
        + Students[5][3] + "\t"
        + Students[5][4]);
        System.out.println(Students[6][0] + "\t"
        + Students[6][1] + "\t"
        + Students[6][2] + "\t"
        + Students[6][3] + "\t"
        + Students[6][4]);
        System.out.println(Students[7][0] + "\t"
        + Students[7][1] + "\t"
        + Students[7][2] + "\t"
        + Students[7][3] + "\t"
        + Students[7][4]);
        System.out.println(Students[8][0] + "\t"
        + Students[8][1] + "\t"
        + Students[8][2] + "\t"
        + Students[8][3] + "\t"
        + Students[8][4]);
        System.out.println(Students[9][0] + "\t"
        + Students[9][1] + "\t"
        + Students[9][2] + "\t"
        + Students[9][3] + "\t"
        + Students[9][4]);

        System.out.println("\nPrinting using loops:");
        for (int i = 0; i < Students.length; i++) {
            System.out.println(Students[i][0] + "\t" 
            + Students[i][1] + "\t" 
            + Students[i][2] + "\t" 
            + Students[i][3] + "\t" 
            + Students[i][4]);
        }
    }
    
}
