
public class GreaterAgeArray {
    public static void main(String[] args) {
        String[][] Students = {
                { "Rajan", "21" },
                { "Mohan", "50" },
                { "Rohan", "35" }
        };
        int ageint1 = Integer.parseInt(Students[0][1]);
        int ageint2 = Integer.parseInt(Students[1][1]);
        int ageint3 = Integer.parseInt(Students[2][1]);

        if (ageint1 > ageint2 && ageint1 > ageint3) {
            System.out.println(Students[0][0] + " is Older.");
        } else if (ageint2 > ageint1 && ageint2 > ageint3) {
            System.out.println(Students[1][0] + " is Older.");
        } else {
            System.out.println(Students[2][0] + " is Older.");
        }

    }
}
