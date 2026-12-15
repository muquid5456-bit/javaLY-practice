import java.util.Scanner;
class L1q7
{
    public static void main(String []args)
    {
        Scanner L1q7=new Scanner (System.in);
        int marks=L1q7.nextInt();
        if(marks>=91 && marks<=100)
        {
            System.out.println("A");
        }
        else if(marks>=81 && marks<=90)
        {
            System.out.println("B");
        }
else if(marks>=80 && marks<=71)
{
System.out.println("c");
}
else if(marks<=70 && marks>=35)
{
System.out.println("PASS");
}
else
{
    System.out.println("FAIL");
}
}
}