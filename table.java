import java.util.Scanner;

/**
 * Write a description of class table here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class table
{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int i;
         System.out.println(" enter a number");
         i=sc.nextInt();
         for( int j=1;j<=10;j++){
              System.out.println(i + "*" +j +"=" +i*j);
             
         }
        
    }
}