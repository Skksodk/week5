
/**
 * Write a description of class series here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class series
{
    public static void main(String[] args) {

        System.out.println("\nFOR loop");
        for (int i = 1; i <= 10; i++) {
            System.out.print(2 * i + ", ");
        }

        System.out.println("\nwhile loop:");
        int j = 1;
        while (j <= 10) {
            System.out.print(2 * j + ",");
            j++;
        }

        System.out.println("\n do while loop:");
        int k = 1;
        do {
            System.out.print(2 * k + " , ");
            k++;
        } while (k <= 10);
    }
}
