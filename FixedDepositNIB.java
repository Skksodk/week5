import java.util.Scanner;

/**
 * Write a description of class FixedDepositNIB here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FixedDepositNIB
{

    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        String choice="yes";
        while(choice.equals("yes"))
        {
          System.out.println("Enter your deposit amount(Minimum amount : 1000):");
          double p=sc.nextDouble();
          if (p<1000)
          {
              System.out.println("Minimum deposit not met");
              continue;
          }
          System.out.println("Enter annual interest rate( 8-12% ) :");
          double r=sc.nextDouble();
          
          System.out.println("Enter duration period in years :");
          int t=sc.nextInt();
          if (t>5)
          {
              System.out.println("Error! Max duration is 5 years. PLese check again.");
              continue;
          }
          
          int month=t*12;
          double rateper_m=r/1200;
          double balance=p;
        
          for (int i=1; i<=month; i++)
          {
              double interest= balance*rateper_m;
              balance=balance+interest ; 
          }
          
          double A=balance ; 
          double fee_rate=0.005;
          double fee=A*fee_rate;
          double finalamt=A-fee;
          System.out.println("***\tFD RESULT\t***");
          System.out.println("The principal is Rs." +p);
          System.out.println("Annual Rate(%)=" +r );
          System.out.println("Monthly Rate(%)=" +rateper_m*100  );
          System.out.println("Duration=" +t +" years\tIn Months= " +month );
          System.out.println("Maturity Amount (before fee)=" +A);
          System.out.println("Total fee at 0.5% fee rate= Rs." +fee);
          System.out.println("Final Amount is Rs." +finalamt);
          System.out.println("\nDo you want to continue (yes/no):");
          choice= sc.next();
        }
        System.out.println("Thank You !! ");
    }

}
