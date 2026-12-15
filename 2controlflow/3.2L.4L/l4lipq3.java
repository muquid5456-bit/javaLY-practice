// 
import java.util.Scanner;
class l4lipq3 
{
  public static void main(String[]args)
  {
    Scanner pq=new Scanner (System.in);
int n1=pq.nextInt();
int n2=pq.nextInt();
int n3=(n1++ + ++n1 + n2++ + ++n2);//n1-- + --n1 + n2-- + --n2, 
System.out.println(n3);
  }
}