import java.util.Scanner;
class l1q9
{
    public static void main(String []args)
    {
        Scanner l1q9 = new Scanner(System.in);

        System.out.print("Enter marks of math: ");
        int math = l1q9.nextInt();

        System.out.print("Enter marks of english: ");
        int english = l1q9.nextInt();

if (math < 40 && english < 40) {
    System.out.println("Math : Fail");
    System.out.println("English : Fail");
} else if (math < 40) {
    System.out.println("Math : Fail");
    System.out.println("English : Pass");
} else if (english < 40) {
    System.out.println("Math : Pass");
    System.out.println("English : Fail");
} else {
    System.out.println("Math : Pass");
    System.out.println("English : Pass");
}











/*if (math < 35)
     {
    System.out.println("Math : Fail");
} 
else
     {
    System.out.println("Math : Pass");
} 

if (english < 35)
     {
    System.out.println("English : Fail");
} 
else
     {
    System.out.println("English : Pass");
} 
if (math < 35 && english < 35) {
    System.out.println("Both subjects are Fail");
} 
else
     {
    System.out.println("Both subjects are Pass");
} */








       /*  if (math < 35 && english < 35) {
    System.out.println("Both subjects are Fail");
} 
    else if (math < 35)
     {
    System.out.println("Math : Fail");
} 
else if (english < 35)
     {
    System.out.println("English : Fail");
} 
else
     {
    System.out.println("Pass");
}*/





    }
}