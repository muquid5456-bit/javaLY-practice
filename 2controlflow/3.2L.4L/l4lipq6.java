//check whether a number is palindrome or not
import java.util.Scanner;
class l4lipq6
{
    public static void main(String[]args)
    {
        Scanner pq=new Scanner(System.in);
int u=pq.nextInt();//128
int s=u;//128,12,1,0
int r=0;
while(s>0)//t,t,t,f
{
int last=s%10;//8,2,1
//int r=s/10;
//int r=0;//8,82,821
r=r*10+last;//8,82,821
//u==last;
s=s/10;//12,1,0
}
if(r==u)
{
     System.out.println("your number is palindrome"); 
}
else
    {
        System.out.println("your number is not a palindrome");
    }
}
// System.out.println("your digit its not a palindrome number");
    }