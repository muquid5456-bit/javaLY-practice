//program to find sum of all even numbers between 1 to n
import java.util.Scanner;
class l1q4
{
    public static void main(String[]args)
    {
        Scanner l1=new Scanner(System.in);
        int n=l1.nextInt();
       int plus=0;
           // for(int i=n;n>=1;n++)
for(int i=1;i<=n;i++)
            {
                 if(i%2==0)
                    plus+=i;
        { 
            } 
        }
        System.out.println(plus);
       }
    }  


 
