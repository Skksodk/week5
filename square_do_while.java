
/**
 * Write a description of class square_do_while here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class square_do_while
{
    public static void main(String[] args){
        int j=0;
        int i=1;
        int sum=0;
        do{
            j=i*i;
            System.out.print(j+" ");
             sum+=j;
            i++;
          
        }
        while(i<=10);
        System.out.println("sum="+sum);
}
    }
    