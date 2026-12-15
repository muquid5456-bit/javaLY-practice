//1, 12, 123, 1234, 12345, 1234, 123, 12, 1
import java.util.Scanner;
class nl2
{
    public static void main(String args[])
    {
        Scanner Scanner=new Scanner(System.in);
        int user=Scanner.nextInt();
        for(int i=1;i<=user;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print(j);
            }
            System.out.println();
        }
        user=user-1;
        for(int i=user;i>=1;i--)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print(j);
            }
            System.out.println();
            user=user-1;
        }
    }
}