import java.util.Scanner;

/**
 * Write a description of class calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class calculator
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        float num1,num2,r;
        char n;
        int operation;
        
        do{
            System.out.println("enter num1");
            num1=sc.nextInt();
            
            System.out.println("enter num2");
            num2=sc.nextInt();
            
            System.out.println(" enter \n'1'for addition \n' 2'for subtraction \n'3'for multliplication\n'4' for division \n");
            operation=sc.nextInt();
            
        switch(operation){
            case 1 : 
                r=num1+num2;
                System.out.println("answer is "+r);
                break;
            case 2 : 
                r=num1-num2;
                System.out.println("answer is "+r);
                break;
            case 3 : 
                r=num1*num2;
                 System.out.println("answer is "+r);
                break;
            case 4 : 
                r=num1/num2;
                  System.out.println("answer is "+r);
                break;
            default:
                System.out.println("invalid ");
        }
           sc.nextLine();
        
        System.out.println(" do you want to continue ? (Y/N)");
            n=sc.nextLine().charAt(0);
        
        }while(n=='y' || n=='Y');
        
    }
}