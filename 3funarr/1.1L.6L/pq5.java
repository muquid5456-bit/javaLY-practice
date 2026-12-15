//function se armstrong 
import java.util.Scanner;
class pq5 
{
public static int input(int user)
{
    int copy=user;
    int count=0;
   for(int i=copy;i>0;)
   {
        count++;
i=i/10;
    }
    int result=0;
while(copy>0)
    {
int last=copy%10;
int power=1;
    for(int i=1;i<=count;i++)
    {
        power=power*last;
    }
    result+=power;
    copy=copy/10;
}
return result;
}
    public static void main(String arg[])
    {
        Scanner Scanner=new Scanner(System.in);
        int user=Scanner.nextInt();
       System.out.println(input(user));
}
}