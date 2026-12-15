//print all odd numbers from 1 to n
import java.util.Scanner;
class pq1
{
    public static void main(String[]args)
    {
        Scanner pq=new Scanner(System.in);
int n1=pq.nextInt();//10
for(int n2=1;n2<=n1;n2++)//n2=1+1 optional, n2=n2+2(n2++)
{
   if(n2%2==1)//if is optional
{
System.out.println(n2);
}
    }
    }
}