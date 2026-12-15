import java.util.Scanner;
class fun5
{
    public static long factorial(long input1,long input2)
    {
        long copy1=input1;
        long copy2=input2;
        long fac1=1;
for(int i=1;i<=copy1;i++)
{
fac1=fac1*i;
}
long minus=copy1-copy2;
long fac2=1;
for(int j=1;j<=minus;j++)
{
    fac2=fac2*j;
}
long ans=0;
ans=fac1/fac2;
System.out.println(ans);
return ans;
    }
    public static void main(String arg[])
    {
        Scanner Scanner=new Scanner(System.in);
        long input1=Scanner.nextInt();
        long input2=Scanner.nextInt();
        factorial(input1, input2);
    }
}