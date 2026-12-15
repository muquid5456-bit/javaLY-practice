import java.util.Scanner;
class pq6
{
    public static boolean armstrong(int user)
    {
        int copy=user;
        int sum=0;
        while (user>0)
             {
           int last=user%10;
sum=sum+last*last*last;
user=user/10;
        }
        if(sum==copy)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public static void main(String arg[])
    {
        Scanner Scanner=new Scanner(System.in);
        int user=Scanner.nextInt();
        for(int i=1;i<=user;i++)
        {
            if(armstrong(i)==true)
            {
                System.out.println(i);
            }
        }
     }
}