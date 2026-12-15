//program to find sum of all odd numbers between 1 to n
import java.util.Scanner;
class l1q5
{
    public static void main(String[]args)
    {
        Scanner l1=new Scanner(System.in);
        int n=l1.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++)
        {
            if(i%2==1)
            {
             sum+=i;
            }   
        }
        System.out.println(sum);
        
    }
}