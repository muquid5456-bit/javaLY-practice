//square pattern, input numbers of rows 5 
import java.util.Scanner;
class pq1
{
    public static void main(String args[])
    {
        Scanner Scanner=new Scanner(System.in);
        int num=Scanner.nextInt();
        for(int i=1;i<=num;i++)
        {
            for(int j=1;j<=num;j++)
            {
                System.out.print("*");
        }
        System.out.println();//\\n#, to isse \n# hi print honga warna \n# se pahele line next hongi fir # print honga
    }
    Scanner.close();
    }
}