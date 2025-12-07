
/**
 * Write a description of class pattern2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class pattern2
{
    public static void main(String[] args)
    {
        for (int i=1;i<=5;i++)
        {
            for(int k=5;k>=i;k--){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++)
            {
                System.out.print(j);
            }
            System.out.print("\n");
        }
    }
        

}