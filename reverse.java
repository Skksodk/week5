import java.util.Scanner;

/**
 * Write a description of class reverse here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class reverse
{
    public static void main(String[] args)
    {
        int n;
        Scanner sc=new Scanner(System.in);
         System.out.println(" enter a positive integer ");
         n=sc.nextInt();
         int rev=0;
          
         while(n!=0){
             int temp=n%10;
             rev=(rev*10)+temp;
             n=n/10;
             
         }
          System.out.println(rev);
    }
}