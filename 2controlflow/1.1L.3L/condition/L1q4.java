//let's suppose you want the computer to decide whether someone well pass or fail in exam based on marks entered?
//how do you think we can do it?
//what are conditionals statements and their use?

import java.util.Scanner;
class L1q4
{
    public static void main(String []args)
    {
        Scanner L1q4 = new Scanner(System.in);

        System.out.print("Enter marks of subject 1: ");
        int math = L1q4.nextInt();

        System.out.print("Enter marks of subject 2: ");
        int english = L1q4.nextInt();

      System.out.print("Enter marks of subject 3: ");
        int s3 = L1q4.nextInt();

        if (s1 >= 35 && s2 >= 35 && s3 >= 35)
        {
            System.out.println("pass");
        }
        else
        {
            System.out.println("fail");
        }        
    }
}