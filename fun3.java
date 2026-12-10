import java.util.Scanner;
class fun3
{
    public static int prime(int first,int second)
    {
        int copy1=first;
        int copy2=second;
        for(int i=copy1;i<copy2;i++)
        {
            if(i%2!=0)
            {
                System.out.println(i);
            }
        }
        return 0;
    }
    public static void main(String arg[])
    {
        Scanner Scanner=new Scanner(System.in);
        int first=Scanner.nextInt();
        int second=Scanner.nextInt();
        prime(first, second);
    }
}