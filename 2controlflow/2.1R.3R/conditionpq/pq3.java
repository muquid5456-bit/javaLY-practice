//check whether a character is alphabet or digit
import java.util.Scanner;
class pq3
{
    public static void main(String[]args)
    {
        Scanner pq=new Scanner(System.in);
         char word=pq.next().charAt(0);
         if((word>='a' && word<='z') || (word>='A' && word<='Z'))
         {
            System.out.println("its a alphabet");
         }
         else
            {
System.out.println("its a digit");
         }
    } 
}