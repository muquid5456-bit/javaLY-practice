import java.util.Scanner;
class fun1
{
    public static int function(int user)
    {
         int copy=user;
//         int count=0;
//         for(int i=1;i<=copy;i++)
//         {
// count++;
// copy=copy/10;
//         }
        int result=0;
        //for(int j=1;j<=count;j++)
        for(int j=1;j<=copy;j++)
        {
    int last=copy%10;
result+=last;
 copy=copy/10;
    }
    return result;
    }
    public static void main(String arg[])
    {
        Scanner Scanner=new Scanner(System.in);
        int user=Scanner.nextInt();
        System.out.println(function(user));
    }
}