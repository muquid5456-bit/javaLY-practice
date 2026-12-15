import java.util.Scanner;
class fun2
{
    public static int num(int one,int two)
    {
if(one>two)
{
System.out.println(one);
return one;
}
else
{
    System.out.println(two);
return two;
}
    }
    public static void main(String args[])
    {
Scanner Scanner=new Scanner(System.in);
int one=Scanner.nextInt();
int two=Scanner.nextInt();
num(one,two);
    }
}