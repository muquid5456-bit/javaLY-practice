// 1 enter two numbers and perform all arithmatic operations  
import java.util.Scanner;

class Hq {
    public static void main(String[] args) {
        Scanner hq = new Scanner(System.in);    
        int a = hq.nextInt();
        int b = hq.nextInt();
int c = hq.nextInt();
int result = (c*(a+b))+((1-c)*(a-b));
        System.out.println("result"+result);
             //  System.out.println(b);
      //  System.out.println(a + b); 
        //System.out.println(a - b);
        //System.out.println(a * b);
        //System.out.println(a / b);
        //System.out.println(a % b);
//int result = (c * (a + b)) + ((1 - c) * (a - b));
    }
}