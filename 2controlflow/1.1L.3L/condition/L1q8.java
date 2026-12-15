 // switch case
import java.util.Scanner;

class L1q8 
{
    public static void main(String []args)
    {
Scanner L1q8=new Scanner(System.in);

System.out.println("please enter only 1 to 7");
int Day=L1q8.nextInt();

switch(Day)
{
case 1:
System.out.println("Monday");
break;

case 2:
System.out.println("Tuesday");
break;

case 3:
System.out.println("Wednesday");
break;

case 4:
System.out.println("Thurseday");
break;

case 5:
System.out.println("FRIDAY");
break;

case 6:
System.out.println("Saterday");
break;

case 7:
System.out.println("Sunday");
break;

default:
System.out.println("PLEASE ENTER ONLY 1 TO 7 NUMBERS");
break;
}
    }
}
